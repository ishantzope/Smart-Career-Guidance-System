package com.guidance.career.service;

import com.guidance.career.domain.CareerProfile;
import com.guidance.career.dto.AdvancedAnswerSubmission;
import com.guidance.career.dto.AnswerSubmission;
import com.guidance.career.dto.QuestionAnswer;
import com.guidance.career.repository.CareerProfileRepository;
import com.guidance.career.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

@Service
public class AnswerAnalysisService {

    private final CareerProfileRepository careerProfileRepository;
    private final QuestionRepository questionRepository;

    public AnswerAnalysisService(CareerProfileRepository profileRepository, QuestionRepository questionRepository) {
        this.careerProfileRepository = profileRepository;
        this.questionRepository = questionRepository;
    }

    public CareerProfile analyzeAnswersAndSave(AnswerSubmission submission) {
        return null;
    }

    public List<CareerProfile> getAllProfiles() {
        return careerProfileRepository.findAll();
    }

    // Advanced Method Tracking Time Metrics & Top-3 Probability Probability
    public CareerProfile analyzeAdvancedAnswersAndSave(AdvancedAnswerSubmission submission) {
        if (submission == null) {
            return saveEmptyProfile("Guest", "Error: No submission received.");
        }

        Map<String, Double> categoryWeightedScores = new HashMap<>();
        int fastCount = 0;
        int slowCount = 0;
        int totalQuestions = 0;

        Map<Long, QuestionAnswer> answers = submission.getAdvancedAnswers();
        if (answers != null && !answers.isEmpty()) {
            totalQuestions = answers.size();
            for (Map.Entry<Long, QuestionAnswer> entry : answers.entrySet()) {
                QuestionAnswer qa = entry.getValue();
                if (qa == null)
                    continue;

                String chosenCategory = qa.getAnswer();
                if (chosenCategory != null && !chosenCategory.isEmpty()
                        && !chosenCategory.equals("Timed Out / No Selection")) {

                    double pointValue = 1.0;
                    long timeTaken = qa.getTimeTakenMs();

                    if ("Other".equals(chosenCategory)) {
                        String customInput = qa.getCustomOtherInput();
                        if (customInput != null && !customInput.trim().isEmpty()) {
                            // Capitalize the first letter for aesthetics
                            String input = customInput.trim();
                            chosenCategory = input.substring(0, 1).toUpperCase() + input.substring(1);
                            pointValue += 0.2;
                        } else {
                            chosenCategory = "General Aptitude";
                        }
                    }

                    if (timeTaken > 0) {
                        if (timeTaken < 3000) {
                            pointValue += 0.5;
                            fastCount++;
                        } else if (timeTaken > 20000) {
                            pointValue -= 0.3;
                            slowCount++;
                        }
                    }

                    categoryWeightedScores.put(chosenCategory,
                            categoryWeightedScores.getOrDefault(chosenCategory, 0.0) + pointValue);
                }
            }
        }

        List<String> userCustomAdditions = new ArrayList<>();
        if (answers != null) {
            for (QuestionAnswer qa : answers.values()) {
                if (qa != null && "Other".equals(qa.getAnswer()) && qa.getCustomOtherInput() != null
                        && !qa.getCustomOtherInput().trim().isEmpty()) {
                    userCustomAdditions.add(qa.getCustomOtherInput().trim());
                }
            }
        }

        String interests = submission.getCustomInterests();
        if (interests != null && !interests.trim().isEmpty()) {
            for (String key : new ArrayList<>(categoryWeightedScores.keySet())) {
                categoryWeightedScores.put(key, categoryWeightedScores.get(key) + 0.1);
            }
        }

        double totalPoints = 0;
        for (Double val : categoryWeightedScores.values())
            totalPoints += val;

        List<Map.Entry<String, Double>> sortedCategories = new ArrayList<>(categoryWeightedScores.entrySet());
        Collections.sort(sortedCategories, new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(Map.Entry<String, Double> e1, Map.Entry<String, Double> e2) {
                return e2.getValue().compareTo(e1.getValue());
            }
        });

        StringBuilder analysisBuilder = new StringBuilder();
        String topCategory = "General Aptitude";

        if (sortedCategories.isEmpty()) {
            analysisBuilder.append("### AI Career Probability Report\n\n")
                    .append("Diagnosis: Insufficient dynamic data. We recommend further exploration across all general areas.");
        } else {
            topCategory = sortedCategories.get(0).getKey();
            analysisBuilder.append("### AI Career Probability Report\n\n");

            double maxVal = sortedCategories.get(0).getValue();
            long maxPct = (totalPoints > 0) ? Math.round((maxVal / totalPoints) * 100) : 0;
            analysisBuilder.append("**MAXIMUM PROBABILITY**: ").append(topCategory)
                    .append(" (").append(maxPct).append("% Match)\n");

            if (sortedCategories.size() > 1) {
                double medVal = sortedCategories.get(1).getValue();
                long medPct = (totalPoints > 0) ? Math.round((medVal / totalPoints) * 100) : 0;
                analysisBuilder.append("**MEDIUM PROBABILITY**: ").append(sortedCategories.get(1).getKey())
                        .append(" (").append(medPct).append("% Match)\n");
            }

            if (sortedCategories.size() > 2) {
                double minVal = sortedCategories.get(2).getValue();
                long minPct = (totalPoints > 0) ? Math.round((minVal / totalPoints) * 100) : 0;
                analysisBuilder.append("**MINIMUM PROBABILITY**: ").append(sortedCategories.get(2).getKey())
                        .append(" (").append(minPct).append("% Match)\n");
            }

            analysisBuilder.append("\n**Career Pathway Analysis**: ").append(getCategoryDescription(topCategory));

            analysisBuilder.append("\n\n**Psychological Insights**: ");
            if (totalQuestions > 0 && fastCount > (totalQuestions * 0.3)) {
                analysisBuilder
                        .append("You exhibited extreme decisiveness. You thrive in high-pressure environments. ");
            } else if (totalQuestions > 0 && slowCount > (totalQuestions * 0.3)) {
                analysisBuilder.append(
                        "You are extremely analytical, carefully weighing options. Suitable for strategic roles. ");
            } else {
                analysisBuilder.append("You maintain a balanced approach, combining intuition with logic. ");
            }

            if (interests != null && !interests.trim().isEmpty()) {
                analysisBuilder.append("\n\n**Custom Interests Logged**: ").append(interests);
            }

            if (!userCustomAdditions.isEmpty()) {
                analysisBuilder.append("\n**Unique Passions Identified**: ")
                        .append(String.join(", ", userCustomAdditions));
            }

            String personalGoal = submission.getPersonalCareerGoal();
            if (personalGoal != null && !personalGoal.trim().isEmpty()) {
                analysisBuilder.append("\n\n**Personal Ambition alignment**: ")
                        .append("You specifically mentioned an interest in '").append(personalGoal).append("'. ");

                // Add a small dynamic alignment note
                if (personalGoal.toLowerCase().contains(topCategory.toLowerCase().split(" ")[0])) {
                    analysisBuilder.append("This aligns perfectly with your top behavioral match!");
                } else {
                    analysisBuilder.append("While this differs from your primary behavioral scores, your '")
                            .append(topCategory)
                            .append("' traits provide a strong foundation for success in this path.");
                }
            }

            analysisBuilder.append(getRoadmap(topCategory));

            analysisBuilder.append("\n||GRAPH_DATA||").append(categoryWeightedScores.toString());
        }

        return saveProfile(submission.getUsername(), analysisBuilder.toString(),
                sortedCategories.isEmpty() ? 0 : (int) (sortedCategories.get(0).getValue() * 10));
    }



    private String getRoadmap(String category) {
        if (category == null) category = "General Field";
        String lower = category.toLowerCase();
        
        if (lower.contains("software") || lower.contains("technology") || lower.contains("engineering")) {
            return "\n\n### Career Roadmap to Success in " + category + "\n" +
                   "1. **Foundation (Months 1-6):** Master core programming languages (Python, Java/C++). Build fundamental data structures and algorithms capability.\n" +
                   "2. **Skill Acquisition (Months 6-12):** Develop deep expertise in a specific tech stack (React, Spring Boot, Node.js). Build comprehensive GitHub projects.\n" +
                   "3. **System Architecture (Year 1-2):** Scale your knowledge to Cloud platforms (AWS/Azure), CI/CD pipelines, and microservices databases.\n" +
                   "4. **Open Source & Internships (Year 2):** Connect with the community, contribute to open source code, and secure technical internships.\n" +
                   "5. **Career Launch (Year 3+):** Target Software Engineering roles. Master system design interviews and continually adapt to new frameworks.";
        }
        
        if (lower.contains("healthcare") || lower.contains("medical") || lower.contains("psychology")) {
            return "\n\n### Career Roadmap to Success in " + category + "\n" +
                   "1. **Academic Foundation (Years 1-2):** Major in Pre-Med, Biology, or Psychology. Maintain immense discipline in chemistry and life sciences.\n" +
                   "2. **Clinical Exposure (Years 2-3):** Shadow active doctors, volunteer in rapid-response clinics, or attain EMT basic certifications.\n" +
                   "3. **Advanced Education (Years 3-4):** Take your primary entrance exams and aggressively apply to highly targeted Medical/Graduate Programs.\n" +
                   "4. **Specialization (Residency):** Identify your exact biological/psychological niche and commit to an extended period of specialized residency training.\n" +
                   "5. **Career Launch (Attending):** Emerge entirely certified and prepared to save lives as a licensed practitioner or clinical researcher.";
        }
        
        if (lower.contains("finance") || lower.contains("banking") || lower.contains("business")) {
            return "\n\n### Career Roadmap to Success in " + category + "\n" +
                   "1. **Quantitative Foundation (Months 1-8):** Dive deep into financial modeling, microeconomics, and advanced statistical analysis programs.\n" +
                   "2. **Certifications (Year 1):** Begin tracking toward globally recognized certifications (CFA Level 1, CPA, or specific management certs).\n" +
                   "3. **Strategic Networking (Years 1-2):** Aggressively network within investment firms, corporate strategy divisions, or private wealth management groups.\n" +
                   "4. **High-Stress Internships (Year 2-3):** Secure summer analyst or consulting internship roles to build a robust financial reputation.\n" +
                   "5. **Career Launch (Year 3+):** Leverage your network and analytical speed to attain full-time analyst, banking, or strategic management roles.";
        }
        
        if (lower.contains("arts") || lower.contains("creative") || lower.contains("design") || lower.contains("media")) {
            return "\n\n### Career Roadmap to Success in " + category + "\n" +
                   "1. **Core Mechanics (Months 1-6):** Master the industry-standard design tools natively (Adobe Creative Cloud, Figma, Maya) and study fundamental design theory.\n" +
                   "2. **Vision Casting (Months 6-12):** Transition from tutorials to building a massive, highly curated personal portfolio of unique visual creations.\n" +
                   "3. **Exposure (Year 1-2):** Post aggressively on Dribbble/Behance/Socials. Hunt down small freelance gigs to build an initial client roster and reputation.\n" +
                   "4. **Agency Experience (Year 2):** Secure an internship or junior role at a creative agency to understand commercial design workflows.\n" +
                   "5. **Career Launch (Year 3+):** Operate independently as a highly sought-after freelancer or transition to an Art/Creative Director role across media.";
        }
        
        if (lower.contains("sport") || lower.contains("cricket") || lower.contains("football") || lower.contains("athletic")) {
            return "\n\n### Career Roadmap to Success in " + category + "\n" +
                   "1. **Physical & Mental Setup (Months 1-6):** Begin rigorous physical conditioning. Study the strategies and rules of the sport relentlessly.\n" +
                   "2. **Local Clubs & Academies (Months 6-12):** Join local teams or academies. Immerse yourself in competitive environments.\n" +
                   "3. **State/Regional Level (Year 1-2):** Participate in regional tournaments. Focus on nutrition and advanced tactical training.\n" +
                   "4. **Professional Trials (Year 2-3):** Attend selection camps and trials for professional leagues or national teams. Secure a sports agent if necessary.\n" +
                   "5. **Professional Career & Beyond:** Launch your professional career. Continuously improve performance and prepare for post-athletic roles like coaching or sports management.";
        }

        return "\n\n### Custom Career Roadmap to Success in " + category + "\n" +
               "1. **Foundation (Months 1-6):** Systematically research the core educational prerequisites required to enter the " + category + " industry. Begin immediate self-study.\n" +
               "2. **Skill Acquisition (Months 6-18):** Identify the 3 most important technical/soft skills in the industry and spend 100+ hours mastering them natively.\n" +
               "3. **Networking & Mentorship (Months 12-24):** Create a highly optimized professional profile. Connect directly with 20+ veterans in the " + category + " sector.\n" +
               "4. **Advanced Specialization (Years 2-3):** Become a niche expert. Do not remain a generalist—find a hyper-specific gap in the market and fill it.\n" +
               "5. **Career Launch (Year 3+):** Present your portfolio/resume directly to decision-makers and execute your entry into the field at an extremely high level.";
    }

    private CareerProfile saveEmptyProfile(String user, String msg) {
        CareerProfile p = new CareerProfile();
        p.setUsername(user);
        p.setRecommendedCareer(msg);
        return careerProfileRepository.save(p);
    }

    private CareerProfile saveProfile(String user, String diag, int score) {
        CareerProfile p = new CareerProfile();
        p.setUsername(user != null ? user : "Guest");
        p.setRecommendedCareer(diag);
        p.setScore(score);
        return careerProfileRepository.save(p);
    }

    private String getCategoryDescription(String category) {
        if (category == null)
            return "Your profile shows a versatile set of skills suitable for many emerging fields. We recommend exploring roles that combine technology with human-centric solutions.";

        String lower = category.toLowerCase();
        if (lower.contains("software") || lower.contains("technology"))
            return "You possess a strong logical framework. You are best suited for roles involving complex system architecture, software development, or AI engineering where precise problem-solving is key.";
        if (lower.contains("mathematics") || lower.contains("data science"))
            return "Your ability to find patterns in numbers is exceptional. Careers in Data Science, Actuarial Analysis, or Quantitative Research will allow you to leverage your analytical depth.";
        if (lower.contains("healthcare") || lower.contains("medical") || lower.contains("psychology"))
            return "You demonstrate high empathy and biological interest. A career in Clinical Medicine, specialized Therapy, or Healthcare Administration would allow you to make a direct human impact.";
        if (lower.contains("finance") || lower.contains("banking"))
            return "You have a natural grasp of risk and valuation. Strategic roles in Investment Banking, Fintech, or Economic Forecasting match your calculated decision-making style.";
        if (lower.contains("arts") || lower.contains("creative") || lower.contains("media") || lower.contains("design"))
            return "Your conceptual thinking is a rare asset. You should pursue roles in Digital Design, Creative Direction, or Media Production where your unique vision can solve visual puzzles.";
        if (lower.contains("business") || lower.contains("management"))
            return "You are a natural coordinator. Leadership roles in Corporate Strategy, Operations Management, or Entrepreneurship will utilize your ability to align people and resources.";
        if (lower.contains("law") || lower.contains("policy") || lower.contains("compliance"))
            return "Your respect for structure and debate is clear. You are well-suited for Legal Practice, Public Policy, or Corporate Governance where precision in language and logic is paramount.";
        if (lower.contains("science") || lower.contains("research") || lower.contains("astrobiology"))
            return "Your curiosity drives you toward discovery. Careers in Academic Research, Biotechnology, or Environmental Science fit your desire to unlock the secrets of the natural world.";
        if (lower.contains("skilled trades") || lower.contains("mechanics"))
            return "You have a high spatial intelligence and a hands-on approach. Precision Engineering, Advanced Robotics Maintenance, or Industrial Design are excellent paths for you.";
        if (lower.contains("aerospace") || lower.contains("engineering"))
            return "Your mind reaches for the stars. Aerospace Engineering, Robotics, or Renewable Energy systems will challenge your ability to build complex physical infrastructures.";
        if (lower.contains("education") || lower.contains("social"))
            return "You find fulfillment in the growth of others. Teaching, Social Work, or Human Resource Development are fields where your guidance will be most valuable.";
        if (lower.contains("journalism") || lower.contains("media"))
            return "You have a talent for storytelling and investigation. A career in Investigative Journalism, Content Strategy, or Public Relations would benefit from your critical eye.";
        if (lower.contains("sport") || lower.contains("cricket") || lower.contains("football") || lower.contains("athletic"))
            return "You have high physical and strategic intelligence. A career in " + category + " or Sports Management fits your energetic and competitive nature perfectly.";

        return "Your profile is unique and multi-disciplinary. You likely thrive in 'Hybrid' roles that bridge the gap between technical execution and creative strategy.";
    }
}

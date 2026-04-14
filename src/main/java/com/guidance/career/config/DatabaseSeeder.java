package com.guidance.career.config;

import com.guidance.career.domain.Question;
import com.guidance.career.repository.QuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DatabaseSeeder {

        @Bean
        public CommandLineRunner initDatabase(QuestionRepository questionRepository) {
                return args -> {
                        if (questionRepository.count() == 0) {

                                Question u1 = new Question();
                                u1.setText("Logic Sequence: 3, 9, 27, 81, ?");
                                u1.setOptionA("162");
                                u1.setCategoryA("Mathematics & Data Science");
                                u1.setOptionB("243");
                                u1.setCategoryB("Mathematics & Data Science");
                                u1.setOptionC("324");
                                u1.setCategoryC("Business & Management");
                                u1.setOptionD("729");
                                u1.setCategoryD("Science & Research");
                                u1.setTimerSeconds(30);

                                Question u2 = new Question();
                                u2.setText("If robots outperform doctors in diagnosis, society should:");
                                u2.setOptionA("Replace doctors completely");
                                u2.setCategoryA("Technology & Software Engineering");
                                u2.setOptionB("Use robots to assist doctors");
                                u2.setCategoryB("Healthcare & Medicine");
                                u2.setOptionC("Ban robots from medicine");
                                u2.setCategoryC("Law & Public Policy");
                                u2.setOptionD("Ignore the technology");
                                u2.setCategoryD("Arts & Media");

                                Question u3 = new Question();
                                u3.setText("Finance: ₹10,000 invested at 10% compound interest for 2 years becomes:");
                                u3.setOptionA("₹11,000");
                                u3.setCategoryA("Business & Management");
                                u3.setOptionB("₹12,000");
                                u3.setCategoryB("Business & Management");
                                u3.setOptionC("₹12,100");
                                u3.setCategoryC("Finance & Investment Banking");
                                u3.setOptionD("₹12,200");
                                u3.setCategoryD("Finance & Investment Banking");
                                u3.setTimerSeconds(30);
                                u3.setImageUrl("images/finance_terminal.png");

                                Question u4 = new Question();
                                u4.setText("Logic: If all hackers are coders and some coders are gamers, then:");
                                u4.setOptionA("All gamers are hackers");
                                u4.setCategoryA("Technology & Software Engineering");
                                u4.setOptionB("Some gamers may be hackers");
                                u4.setCategoryB("Technology & Software Engineering");
                                u4.setOptionC("No gamer is a hacker");
                                u4.setCategoryC("Science & Research");
                                u4.setOptionD("All coders are hackers");
                                u4.setCategoryD("Mathematics & Data Science");
                                uTimer(u4, 30);

                                Question u5 = new Question();
                                u5.setText("Economics: If demand exceeds supply, price:");
                                u5.setOptionA("Falls");
                                u5.setCategoryA("Finance & Investment Banking");
                                u5.setOptionB("Rises");
                                u5.setCategoryB("Business & Corporate Management");
                                u5.setOptionC("Stays same");
                                u5.setCategoryC("Law & Public Policy");
                                u5.setOptionD("Random");
                                u5.setCategoryD("Arts & Media");

                                Question u6 = new Question();
                                u6.setText("Logic: A painted blue cube (3x3x3) is cut into 27 small cubes. How many have exactly 2 painted faces?");
                                u6.setOptionA("6");
                                u6.setCategoryA("Mathematics & Data Science");
                                u6.setOptionB("8");
                                u6.setCategoryB("Skilled Trades & Mechanics");
                                u6.setOptionC("12");
                                u6.setCategoryC("Mathematics & Data Science");
                                u6.setOptionD("24");
                                u6.setCategoryD("Arts & Media");
                                u6.setTimerSeconds(30);
                                u6.setImageUrl("images/cube_logic.png");

                                Question u7 = new Question();
                                u7.setText("Philosophy: If teleportation creates a copy instead of moving you, who is real?");
                                u7.setOptionA("Original");
                                u7.setCategoryA("Science & Research");
                                u7.setOptionB("Copy");
                                u7.setCategoryB("Technology & Software Engineering");
                                u7.setOptionC("Both");
                                u7.setCategoryC("Law & Public Policy");
                                u7.setOptionD("Neither");
                                u7.setCategoryD("Arts & Media");

                                Question u8 = new Question();
                                u8.setText("Finance: Stock doubles and then falls 50%. Net result?");
                                u8.setOptionA("Gain 50%");
                                u8.setCategoryA("Mathematics & Data Science");
                                u8.setOptionB("No gain/loss");
                                u8.setCategoryB("Finance & Investment Banking");
                                u8.setOptionC("Loss 25%");
                                u8.setCategoryC("Finance & Investment Banking");
                                u8.setOptionD("Loss 50%");
                                u8.setCategoryD("Business & Corporate Management");
                                u8.setTimerSeconds(30);

                                Question u9 = new Question();
                                u9.setText("Society: Democracy is strongest when citizens:");
                                u9.setOptionA("Vote wisely");
                                u9.setCategoryA("Law & Public Policy");
                                u9.setOptionB("Follow trends");
                                u9.setCategoryB("Arts & Media");
                                u9.setOptionC("Stay silent");
                                u9.setCategoryC("Skilled Trades & Mechanics");
                                u9.setOptionD("Avoid politics");
                                u9.setCategoryD("Business & Corporate Management");

                                // --- ORIGINAL 25 IMPACTFUL QUESTIONS ---

                                Question q1 = new Question();
                                q1.setText("When faced with a complex problem, which approach do you naturally take?");
                                q1.setOptionA("Analyze data and engineer a logic-based solution.");
                                q1.setCategoryA("Technology & Software Engineering");
                                q1.setOptionB("Examine human elements for a social resolution.");
                                q1.setCategoryB("Education & Social Services");
                                q1.setOptionC("Draft a creative, out-of-the-box conceptual design.");
                                q1.setCategoryC("Arts & Media");
                                q1.setOptionD("Consult the rulebook and debate precedents.");
                                q1.setCategoryD("Law & Public Policy");

                                Question q2 = new Question();
                                q2.setText("If you had a free weekend with no obligations, you would most likely:");
                                q2.setOptionA("Build or repair a physical machine.");
                                q2.setCategoryA("Skilled Trades & Mechanics");
                                q2.setOptionB("Volunteer at a local health clinic.");
                                q2.setCategoryB("Healthcare & Medicine");
                                q2.setOptionC("Organize a group event and manage logistics.");
                                q2.setCategoryC("Business & Corporate Management");
                                q2.setOptionD("Conduct a science experiment or research.");
                                q2.setCategoryD("Science & Research");

                                Question q3 = new Question();
                                q3.setText("Imagine humanity is building its first colony on Mars. What is your ideal role?");
                                q3.setOptionA("Designing life-support systems and robotics.");
                                q3.setCategoryA("Aerospace & Advanced Engineering");
                                q3.setOptionB("Studying alien soil and research.");
                                q3.setCategoryB("Science & Astrobiology");
                                q3.setOptionC("Establishing the colony's laws and governance.");
                                q3.setCategoryC("Law & Public Policy");
                                q3.setOptionD("Ensuring psychological well-being of colonists.");
                                q3.setCategoryD("Psychology & Healthcare");
                                q3.setImageUrl("images/mars_colony.png");

                                Question q4 = new Question();
                                q4.setText("You are given a massive dataset of a company's performance. You prefer to:");
                                q4.setOptionA("Use pure math to find hidden patterns.");
                                q4.setCategoryA("Mathematics & Data Science");
                                q4.setOptionB("Analyze cash flow and predict valuations.");
                                q4.setCategoryB("Finance & Investment Banking");
                                q4.setOptionC("Turn the data into an interactive visual infographic.");
                                q4.setCategoryC("Arts & Visual Graphic Design");
                                q4.setOptionD("Write a news article predicting outcomes.");
                                q4.setCategoryD("Journalism & Media");

                                Question q5 = new Question();
                                q5.setText("How do you prefer to handle your personal finances?");
                                q5.setOptionA("Using algorithmic trading bots.");
                                q5.setCategoryA("Technology & Software Engineering");
                                q5.setOptionB("Tracking market trends and diversifying.");
                                q5.setCategoryB("Finance & Investment Banking");
                                q5.setOptionC("Following tax laws and legal compliance.");
                                q5.setCategoryC("Law & Corporate Compliance");
                                q5.setOptionD("Spending on creative personal projects.");
                                q5.setCategoryD("Arts & Media");

                                Question q6 = new Question();
                                q6.setText("Which invention do you believe is most critical for humanity's future?");
                                q6.setOptionA("Quantum computers for molecular simulation.");
                                q6.setCategoryA("Technology & Software Engineering");
                                q6.setOptionB("A perfectly efficient global fusion grid.");
                                q6.setCategoryB("Science & Astrobiology");
                                q6.setOptionC("A cure for all neurodegenerative diseases.");
                                q6.setCategoryC("Healthcare & Medicine");
                                q6.setOptionD("A global digital inflation-immune currency.");
                                q6.setCategoryD("Finance & Investment Banking");

                                Question q7 = new Question();
                                q7.setText("Which of these headlines would you click on first?");
                                q7.setOptionA("Algorithm Solves Millennium Math Problem.");
                                q7.setCategoryA("Mathematics & Data Science");
                                q7.setOptionB("Stock Market Surges as AI Profits Soar.");
                                q7.setCategoryB("Finance & Investment Banking");
                                q7.setOptionC("Supreme Court Rules on Privacy Rights.");
                                q7.setCategoryC("Law & Public Policy");
                                q7.setOptionD("Scientists Discover New Extremophiles.");
                                q7.setCategoryD("Science & Astrobiology");

                                Question q8 = new Question();
                                q8.setText("What is your primary motivation in life?");
                                q8.setOptionA("Unlocking secrets through logic and data.");
                                q8.setCategoryA("Mathematics & Data Science");
                                q8.setOptionB("Achieving financial independence.");
                                q8.setCategoryB("Finance & Investment Banking");
                                q8.setOptionC("Serving others and making the world empathetic.");
                                q8.setCategoryC("Education & Social Services");
                                q8.setOptionD("Perfecting your craft and creating unique art.");
                                q8.setCategoryD("Arts & Visual Graphic Design");

                                // Adding more to fill out the requirement
                                Question q9 = new Question();
                                q9.setText("If you were a researcher, what breakthrough would you strive for?");
                                q9.setOptionA(" curing rare genetic diseases.");
                                q9.setCategoryA("Healthcare & Medicine");
                                q9.setOptionB("More equitable public health policy.");
                                q9.setCategoryB("Education & Social Services");
                                q9.setOptionC("Building precision surgical robots.");
                                q9.setCategoryC("Aerospace & Advanced Engineering");
                                q9.setOptionD("Sustainable energy from bio-waste.");
                                q9.setCategoryD("Science & Astrobiology");

                                Question q10 = new Question();
                                q10.setText("In a debate about automation, you argue:");
                                q10.setOptionA("Protect worker rights via labor laws.");
                                q10.setCategoryA("Law & Public Policy");
                                q10.setOptionB("Automation increases company profitability.");
                                q10.setCategoryB("Business & Corporate Management");
                                q10.setOptionC("Humans should pivot to more creative jobs.");
                                q10.setCategoryC("Arts & Media");
                                q10.setOptionD("Opportunities to learn system maintenance.");
                                q10.setCategoryD("Skilled Trades & Mechanics");

                                Question q11 = new Question();
                                q11.setText("In an artistic context, which tool would you master?");
                                q11.setOptionA("Unreal Engine 5 for gaming environments.");
                                q11.setCategoryA("Arts & Media");
                                q11.setOptionB("Advanced statistical software like R.");
                                q11.setCategoryB("Finance & Investment Banking");
                                q11.setOptionC("Robotic surgical arm for delicate procedures.");
                                q11.setCategoryC("Healthcare & Medicine");
                                q11.setOptionD("Physical architectural modeling tools.");
                                q11.setCategoryD("Aerospace & Advanced Engineering");

                                Question q12 = new Question();
                                q12.setText("When hearing about a cybersecurity breach, you think:");
                                q12.setOptionA("How to patch the vulnerability.");
                                q12.setCategoryA("Technology & Software Engineering");
                                q12.setOptionB("Legal implications and lawsuits.");
                                q12.setCategoryB("Law & Public Policy");
                                q12.setOptionC("Drop in company's stock value.");
                                q12.setCategoryC("Finance & Investment Banking");
                                q12.setOptionD("Psychological impact on victims.");
                                q12.setCategoryD("Psychology & Healthcare");

                                Question q13 = new Question();
                                q13.setText("If you were writing a book, it would be a:");
                                q13.setOptionA("Hard Sci-Fi novel on alien logic.");
                                q13.setCategoryA("Science & Research");
                                q13.setOptionB("Venture capital guide.");
                                q13.setCategoryB("Business & Corporate Management");
                                q13.setOptionC("Analysis of historical legal cases.");
                                q13.setCategoryC("Law & Public Policy");
                                q13.setOptionD("Visually rich graphic novel.");
                                q13.setCategoryD("Arts & Visual Graphic Design");

                                Question q14 = new Question();
                                q14.setText("In a strategic board game, your primary strategy is:");
                                q14.setOptionA("Optimizing resource generation.");
                                q14.setCategoryA("Finance & Investment Banking");
                                q14.setOptionB("Reading opponents' psychology.");
                                q14.setCategoryB("Psychology & Healthcare");
                                q14.setOptionC("Finding mechanics to exploit in rules.");
                                q14.setCategoryC("Law & Corporate Compliance");
                                q14.setOptionD("Building Nerrative civilizations.");
                                q14.setCategoryD("Arts & Media");

                                Question q15 = new Question();
                                q15.setText("If you were start a new business, what would it be?");
                                q15.setOptionA("Scaling AI-powered software.");
                                q15.setCategoryA("Technology & Software Engineering");
                                q15.setOptionB("Luxury boutique hotel brand.");
                                q15.setCategoryB("Business & Corporate Management");
                                q15.setOptionC("Non-profit for orphan education.");
                                q15.setCategoryC("Education & Social Services");
                                q15.setOptionD("Workshop for precision electric vehicles.");
                                q15.setCategoryD("Skilled Trades & Mechanics");

                                Question q16 = new Question();
                                q16.setText("How do you typically solve a complex puzzle?");
                                q16.setOptionA("Breaking it into logical sub-problems.");
                                q16.setCategoryA("Mathematics & Data Science");
                                q16.setOptionB("Using intuition for the 'big picture'.");
                                q16.setCategoryB("Arts & Media");
                                q16.setOptionC("Collaborating with a moderating team.");
                                q16.setCategoryC("Education & Social Services");
                                q16.setOptionD("Testing every possibility systematically.");
                                q16.setCategoryD("Technology & Software Engineering");

                                Question q17 = new Question();
                                q17.setText("Sequence: 1, 1, 2, 3, 5, 8... Your reaction?");
                                q17.setOptionA("Identifying Fibonacci in nature.");
                                q17.setCategoryA("Mathematics & Data Science");
                                q17.setOptionB("Implementing a recursive Java function.");
                                q17.setCategoryB("Technology & Software Engineering");
                                q17.setOptionC("Applying golden ratio to architecture.");
                                q17.setCategoryC("Arts & Visual Graphic Design");
                                q17.setOptionD("Calculating exponential growth rates.");
                                q17.setCategoryD("Finance & Investment Banking");

                                Question q18 = new Question();
                                q18.setText("In a futuristic society, where would you live?");
                                q18.setOptionA("High-tech hyper-city on data.");
                                q18.setCategoryA("Technology & Software Engineering");
                                q18.setOptionB("Peaceful community on education.");
                                q18.setCategoryB("Education & Social Services");
                                q18.setOptionC("Underwater research base on biology.");
                                q18.setCategoryC("Science & research");
                                q18.setOptionD("Terraformed asteroid manufacturing.");
                                q18.setCategoryD("Skilled Trades & Mechanics");

                                Question q19 = new Question();
                                q19.setText("How do you feel about high-stakes negotiations?");
                                q19.setOptionA("Enjoy the intellectual battle of wits.");
                                q19.setCategoryA("Business & Corporate Management");
                                q19.setOptionB("Necessary for fair and just outcomes.");
                                q19.setCategoryB("Law & Public Policy");
                                q19.setOptionC("Prefer analyzing technical data behind deal.");
                                q19.setCategoryC("Technology & Software Engineering");
                                q19.setOptionD("Stressful, prefer solo creative work.");
                                q19.setCategoryD("Arts & Media");

                                Question q20 = new Question();
                                q20.setText("What impact do you want your career to have?");
                                q20.setOptionA("Advancing scientific discovery.");
                                q20.setCategoryA("Science & Research");
                                q20.setOptionB("Improving lives via healthcare.");
                                q20.setCategoryB("Psychology & Healthcare");
                                q20.setOptionC("Building infrastructure and tools.");
                                q20.setCategoryC("Skilled Trades & Mechanics");
                                q20.setOptionD("Creating beautiful inspiring art.");
                                q20.setCategoryD("Arts & Visual Graphic Design");

                                Question q21 = new Question();
                                q21.setText("Which captures your attention in a Sci-Fi movie?");
                                q21.setOptionA("Theoretical physics of FTL travel.");
                                q21.setCategoryA("Science & Astrobiology");
                                q21.setOptionB("Sleek UI and AI computer systems.");
                                q21.setCategoryB("Technology & Software Engineering");
                                q21.setOptionC("Intergalactic political drama.");
                                q21.setCategoryC("Business & Corporate Management");
                                q21.setOptionD("Cinematography and costume design.");
                                q21.setCategoryD("Arts & Visual Graphic Design");

                                Question q22 = new Question();
                                q22.setText("If you worked in film, you would be a:");
                                q22.setOptionA("Technical Director for CGI.");
                                q22.setCategoryA("Technology & Software Engineering");
                                q22.setOptionB("Producer for budgets and timelines.");
                                q22.setCategoryB("Business & Corporate Management");
                                q22.setOptionC("Screenwriter for development.");
                                q22.setCategoryC("Arts & Visual Graphic Design");
                                q22.setOptionD("Legal Counsel for contracts.");
                                q22.setCategoryD("Law & Corporate Compliance");

                                Question q23 = new Question();
                                q23.setText("What is your relationship with math?");
                                q23.setOptionA("A beautiful universal language.");
                                q23.setCategoryA("Mathematics & Data Science");
                                q23.setOptionB("Tool for calculating business risk.");
                                q23.setCategoryB("Finance & Investment Banking");
                                q23.setOptionC("Foundation for machines.");
                                q23.setCategoryC("Skilled Trades & Mechanics");
                                q23.setOptionD("Necessary evil for creative projects.");
                                q23.setCategoryD("Arts & Media");

                                Question q24 = new Question();
                                q24.setText("In a climate crisis, you would:");
                                q24.setOptionA("Invest in carbon capture portfolios.");
                                q24.setCategoryA("Finance & Investment Banking");
                                q24.setOptionB("Lobby for international treaties.");
                                q24.setCategoryB("Law & Corporate Compliance");
                                q24.setOptionC("Design vertical floating cities.");
                                q24.setCategoryC("Aerospace & Advanced Engineering");
                                q24.setOptionD("Document impacts via film/literatue.");
                                q24.setCategoryD("Journalism & Media");

                                Question q25 = new Question();
                                q25.setText("How do you contribution solve logic problems?");
                                q25.setOptionA("Algorithms and code.");
                                q25.setCategoryA("Technology & Software Engineering");
                                q25.setOptionB("Rules and precedents.");
                                q25.setCategoryB("Law & Public Policy");
                                q25.setOptionC("Creative conceptual design.");
                                q25.setCategoryC("Arts & Visual Graphic Design");
                                q25.setOptionD("Observation and research.");
                                q25.setCategoryD("Science & Research");

                                questionRepository.saveAll(List.of(
                                                u1, u2, u3, u4, u5, u6, u7, u8, u9,
                                                q1, q2, q3, q4, q5, q6, q7, q8, q9, q10, q11, q12, q13, q14, q15, q16,
                                                q17, q18, q19, q20, q21, q22, q23, q24, q25));
                                System.out.println(
                                                "Full 25 Original questions + 9 Logic/Pictorial (Total 34) seeded successfully!");
                        }
                };
        }

        private void uTimer(Question q, int s) {
                q.setTimerSeconds(s);
        }
}

import base64
import zlib
import urllib.request
import os

# The structure of your workflow mapped natively
mermaid_code = """
flowchart LR
    classDef default fill:#fff,stroke:#333,stroke-width:1px,color:#000;
    
    subgraph Input_Acquisition [Input Acquisition]
        direction TB
        I1[User Credentials & Auth]
        I2[Demographic Inputs]
        I3[34-Question Assessment Data]
        I4[Admin Monitoring Queries]
    end
    
    subgraph Processing_Block [Data Processing Center]
        direction TB
        
        subgraph Pre_Processing [Pre - Processing]
            direction TB
            PP1[Input Validation]
            PP2[User Session Verification]
            PP3[Data Normalization]
        end
        
        subgraph Processing [Processing]
            direction TB
            P1[Response Matrix Scoring]
            P2[Aptitude & Interest Correlation]
            P3[Rule-Based Career Alignment]
            P4[Suitability Metric Analysis]
            
            P1 --> P2
            P2 --> P3
        end
    end
    
    subgraph Decision_Making [Decision Making]
        direction TB
        
        D1[Retrieve User History]
        D2[Evaluate Assessment Output]
        
        D3[Recommendation Logic Matrix]
        
        D4[Career Path Finalization]
        D5[Format Results for UI]
        
        D7[Assessment Logging to DB]
        
        D1 --> D3
        D2 --> D3
        D3 --> D4
        D3 --> D5
    end
    
    subgraph Output_Execution [Output Execution]
        direction TB
        O1[Interactive Career Dashboard]
        O2[Graphical Visualizations]
        O3[Real-Time Admin Console]
        O4[Secure Frontend Output]
    end

    Input_Acquisition ==> Processing_Block
    Processing_Block ==> Decision_Making
    Decision_Making ==> Output_Execution
"""

# Compress and encode for the Kroki image generation API
compressed = zlib.compress(mermaid_code.encode('utf-8'), 9)
encoded = base64.urlsafe_b64encode(compressed).decode('utf-8')
url = f"https://kroki.io/mermaid/png/{encoded}"

print("Downloading diagram from rendering server...")
try:
    req = urllib.request.Request(url, headers={'User-Agent': 'Mozilla/5.0'})
    with urllib.request.urlopen(req) as response:
        img_data = response.read()

    output_path = os.path.join(os.path.dirname(os.path.abspath(__file__)), "workflow_diagram.png")
    with open(output_path, "wb") as f:
        f.write(img_data)
    print(f"Success! Image has been saved directly to: {output_path}")
except Exception as e:
    print(f"Error occurred while generating image: {e}")

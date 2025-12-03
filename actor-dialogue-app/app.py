# app.py

# Dictionary of Tollywood actors and funny dialogues
dialogues = {
    "Mahesh Babu": "I am a gentleman… and also unstoppable!",
    "Prabhas": "Baahubali style – bigger than life!",
    "Allu Arjun": "Pushpa vibes: Thaggede Le! 😎",
    "Pawan Kalyan": "Gabbar Singh mode on!",
    "Ravi Teja": "Mass masala loading… 🔥",
}

# Take actor's name as input
actor = input("Enter names(Mahesh Babu,Prabhas,Allu Arjun,Pawan kalyan,Ravi Teja)")

# Display funny dialogue or default message
print(dialogues.get(actor, "Hmm… I have no dialogue for that actor! 😅"))

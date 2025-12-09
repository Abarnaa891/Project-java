package CreativityBuddy;
import javax.swing.*;
import java.awt.*;
import java.util.Random;


public class CreativityBuddySwing {
    private static final String[] activities = {
        "Try drawing something new today 🎨",
        "Write a short poem or story ✍️",
        "Learn a new word and use it in a sentence 📖",
        "Solve a simple puzzle or riddle 🧩",
        "Try cooking a new recipe 🍳",
        "Go for a short walk and notice 3 new things 🌳",
        "Play a memory game or Sudoku 🧠",
        "Try sketching your surroundings ✏️",
        "Do 10 minutes of meditation 🧘",
        "Create a small DIY craft 🎉",
        "Write down 3 things you’re grateful for 🧘",
        "Do 10–15 minutes of stretching or light exercise 🧘",
        "Journal about your thoughts for 5 minutes 🧩",
        "Meditate or sit quietly and focus on your breath for 2–5 minutes 🧘",
        "Read a few pages of a book 🌳",
        "Draw or doodle something, no matter the skill ✏️",
        "Go for a short mindful walk without your phone 🌳",
        "Listen to calming or uplifting music with full attention 🧩",
        "Declutter one small area (like a drawer or desk) 🌳",
        "Practice recalling 5 events or details from your day ✍️",
        "Write down tomorrow’s top 3 priorities ✍️",
        "Repeat 5 affirmations out loud in front of a mirror ✏️",
        "Try a brain teaser or puzzle for a few minutes 🧩",
        "Drink water slowly and notice each sip ✏️",
        "Light a candle or incense and just sit with it for a moment ✍️"
    };

    // Affirmations
    private static final String[] affirmations = {
        "You are capable of amazing things 🌟",
        "Every small step counts 🚀",
        "Your creativity is limitless ✨",
        "Believe in yourself 💪",
        "Mistakes are proof that you’re trying 📈",
        "You are stronger than you think 💡",
        "Your mind is full of brilliant ideas 🌈",
        "Keep going, you’re doing great 🌻",
        "You are worthy of success 🌞",
        "Focus on progress, not perfection 🌼",
        "You take action towards your goals ❤️",
        "Confidence grows within us every day 🚀 ",
        "Your energy fuels your progress and success ❤️ ",
        "You stay committed, even when things get tough ✨",
        "Your mind is clear, sharp, and attentive 🚀",
        "You direct your energy only to what truly matters 💡",
        "Distractions fade as you choose focus 🚀",
        "Your memory improves every day 💡",
        "You easily absorb and recall information when you need it ✨",
        "Learning comes naturally to you 🚀",
        "Money flows to you in expected and unexpected ways ❤️",
        "You use money wisely and attract financial opportunities 🚀",
        "You are worthy of wealth and prosperity 💡",
        "You give and receive love with ease ❤️",
        "Our relationships are built on trust, respect, and care ✨",
        "You attract people who uplift, support, and inspire you ❤️"
    };

    private final Random random = new Random();

    public void createAndShowGUI() {
        JFrame frame = new JFrame("Creativity & Motivation Buddy");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 300);

        JLabel title = new JLabel("✨ Creativity & Motivation Buddy ✨", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(Color.green);

        JTextArea output = new JTextArea("Click a button to get started!");
        output.setFont(new Font("Arial", Font.PLAIN, 14));
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        output.setEditable(false);

        JButton activityBtn = new JButton("💡 Activity");
        JButton affirmationBtn = new JButton("🌸 Affirmation");
        JButton bothBtn = new JButton("🎯 Both");

        activityBtn.addActionListener(e -> {
            output.setText("💡 Activity Idea: " + getRandomActivity());
        });

        affirmationBtn.addActionListener(e -> {
            output.setText("🌸 Affirmation: " + getRandomAffirmation());
        });

        bothBtn.addActionListener(e -> {
            output.setText("💡 Activity Idea: " + getRandomActivity()
                    + "\n\n🌸 Affirmation: " + getRandomAffirmation());
        });

        // Panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(activityBtn);
        buttonPanel.add(affirmationBtn);
        buttonPanel.add(bothBtn);

        // Layout setup
        frame.setLayout(new BorderLayout(10, 10));
        frame.add(title, BorderLayout.NORTH);
        frame.add(new JScrollPane(output), BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Show window
        frame.setVisible(true);
    }

    private String getRandomActivity() {
        return activities[random.nextInt(activities.length)];
    }

    private String getRandomAffirmation() {
        return affirmations[random.nextInt(affirmations.length)];
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CreativityBuddySwing().createAndShowGUI());
    }
}

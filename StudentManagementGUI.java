import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentManagementGUI extends JFrame {

    private StudentService service;

    private JButton addButton;
    private JButton viewButton;
    private JButton searchButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton exitButton;

    private Font buttonFont = new Font("Arial", Font.BOLD, 18);
    private Font titleFont = new Font("Arial", Font.BOLD, 30);

    public StudentManagementGUI() {

        service = new StudentService();

        setTitle("Student Management System");
        setSize(900,650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(Color.WHITE);

        setLayout(new BorderLayout());

        //-----------------------------------------
        // Title
        //-----------------------------------------

        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM");

        title.setHorizontalAlignment(SwingConstants.CENTER);

        title.setFont(titleFont);

        title.setBorder(BorderFactory.createEmptyBorder(30,0,30,0));

        add(title,BorderLayout.NORTH);

        //-----------------------------------------
        // Buttons
        //-----------------------------------------

        JPanel centerPanel = new JPanel();

        centerPanel.setBackground(Color.WHITE);

        centerPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets=new Insets(15,15,15,15);

        gbc.gridx=0;

        gbc.fill=GridBagConstraints.HORIZONTAL;

        addButton=createButton("Add Student");
        viewButton=createButton("View Students");
        searchButton=createButton("Search Student");
        updateButton=createButton("Update Student");
        deleteButton=createButton("Delete Student");
        exitButton=createButton("Exit");

        gbc.gridy=0;
        centerPanel.add(addButton,gbc);

        gbc.gridy++;
        centerPanel.add(viewButton,gbc);

        gbc.gridy++;
        centerPanel.add(searchButton,gbc);

        gbc.gridy++;
        centerPanel.add(updateButton,gbc);

        gbc.gridy++;
        centerPanel.add(deleteButton,gbc);

        gbc.gridy++;
        centerPanel.add(exitButton,gbc);

        add(centerPanel,BorderLayout.CENTER);

        //-----------------------------------------
        // Events
        //-----------------------------------------

        addButton.addActionListener(e->addStudent());

        viewButton.addActionListener(e->viewStudents());

        searchButton.addActionListener(e->searchStudent());

        updateButton.addActionListener(e->updateStudent());

        deleteButton.addActionListener(e->deleteStudent());

        exitButton.addActionListener(e->System.exit(0));

        setVisible(true);

    }

    //------------------------------------------------

    private JButton createButton(String text){

        JButton btn=new JButton(text);

        btn.setPreferredSize(new Dimension(300,50));

        btn.setFont(buttonFont);

        btn.setFocusPainted(false);

        return btn;

    }

    //------------------------------------------------

    private void addStudent(){

        JTextField id=new JTextField();

        JTextField name=new JTextField();

        JTextField marks=new JTextField();

        Object[] message={

                "Student ID",id,

                "Student Name",name,

                "Student Marks",marks

        };

        int option=JOptionPane.showConfirmDialog(

                this,

                message,

                "Add Student",

                JOptionPane.OK_CANCEL_OPTION

        );

        if(option==JOptionPane.OK_OPTION){

            try{

                int sid=Integer.parseInt(id.getText());

                String sname=name.getText();

                double smarks=Double.parseDouble(marks.getText());

                Student s=new Student(sid,sname,smarks);

                service.addStudent(s);

                JOptionPane.showMessageDialog(this,"Student Added Successfully");

            }

            catch(Exception e){

                JOptionPane.showMessageDialog(this,"Invalid Input");

            }

        }

    }
        //------------------------------------------------

    private void viewStudents(){

        JFrame frame = new JFrame("All Students");

        frame.setSize(600,400);

        frame.setLocationRelativeTo(this);

        String[] columns = {"ID","Name","Marks"};

        DefaultTableModel model = new DefaultTableModel(columns,0);

        JTable table = new JTable(model);

        for(Student s : service.getAllStudents()){

            model.addRow(new Object[]{

                    s.getId(),

                    s.getName(),

                    s.getMarks()

            });

        }

        JScrollPane scroll = new JScrollPane(table);

        frame.add(scroll);

        frame.setVisible(true);

    }

    //------------------------------------------------

    private void searchStudent(){

        String input = JOptionPane.showInputDialog(

                this,

                "Enter Student ID"

        );

        if(input==null) return;

        try{

            int id = Integer.parseInt(input);

            Student s = service.searchStudent(id);

            if(s==null){

                JOptionPane.showMessageDialog(

                        this,

                        "Student Not Found"

                );

            }

            else{

                JOptionPane.showMessageDialog(

                        this,

                        "ID : "+s.getId()

                        +"\nName : "+s.getName()

                        +"\nMarks : "+s.getMarks()

                );

            }

        }

        catch(Exception e){

            JOptionPane.showMessageDialog(

                    this,

                    "Invalid ID"

            );

        }

    }

    //------------------------------------------------

    private void updateStudent(){

        String input = JOptionPane.showInputDialog(

                this,

                "Enter Student ID"

        );

        if(input==null) return;

        try{

            int id = Integer.parseInt(input);

            Student s = service.searchStudent(id);

            if(s==null){

                JOptionPane.showMessageDialog(

                        this,

                        "Student Not Found"

                );

                return;

            }

            JTextField name = new JTextField(s.getName());

            JTextField marks = new JTextField(String.valueOf(s.getMarks()));

            Object[] message = {

                    "Student Name",name,

                    "Student Marks",marks

            };

            int option = JOptionPane.showConfirmDialog(

                    this,

                    message,

                    "Update Student",

                    JOptionPane.OK_CANCEL_OPTION

            );

            if(option==JOptionPane.OK_OPTION){

                service.updateStudent(

                        id,

                        name.getText(),

                        Double.parseDouble(marks.getText())

                );

                JOptionPane.showMessageDialog(

                        this,

                        "Student Updated Successfully"

                );

            }

        }

        catch(Exception e){

            JOptionPane.showMessageDialog(

                    this,

                    "Invalid Input"

            );

        }

    }

    //------------------------------------------------

    private void deleteStudent(){

        String input = JOptionPane.showInputDialog(

                this,

                "Enter Student ID"

        );

        if(input==null) return;

        try{

            int id = Integer.parseInt(input);

            Student s = service.searchStudent(id);

            if(s==null){

                JOptionPane.showMessageDialog(

                        this,

                        "Student Not Found"

                );

                return;

            }

            int option = JOptionPane.showConfirmDialog(

                    this,

                    "Delete Student ?",

                    "Confirm",

                    JOptionPane.YES_NO_OPTION

            );

            if(option==JOptionPane.YES_OPTION){

                service.deleteStudent(id);

                JOptionPane.showMessageDialog(

                        this,

                        "Student Deleted Successfully"

                );

            }

        }

        catch(Exception e){

            JOptionPane.showMessageDialog(

                    this,

                    "Invalid ID"

            );

        }

    }

}
package com.hcl.poc.sms.report.util;

import com.hcl.poc.sms.report.dto.Marks;
import com.hcl.poc.sms.report.dto.Student;
import com.hcl.poc.sms.report.dto.SubjectsDTO;
import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import java.util.List;
import java.io.*;
import java.util.Optional;

public class PdfUtil implements Serializable {

    public static byte[] createStudentProgressReport(Student student, Marks studentMarks) {

        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {

            PdfPTable studentTable = new PdfPTable(3);
            studentTable.setWidthPercentage(60);
            studentTable.setWidths(new int[]{3, 3, 3});

            Font headFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD);

            PdfPCell hcell;
            hcell = new PdfPCell(new Phrase("RollNumber", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Name", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("className", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);

            studentTable.addCell(student.getRollNumber());
            studentTable.addCell(student.getName());
            studentTable.addCell(student.getStudentClass());

            PdfPTable marksTable = new PdfPTable(7);
            marksTable.setWidthPercentage(60);
            marksTable.setWidths(new int[]{2, 3, 3, 3, 3, 3, 2});

            hcell = new PdfPCell(new Phrase("Hindi", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            marksTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("English", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            marksTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Maths", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            marksTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Science", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            marksTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Social", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            marksTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Total Marks", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            marksTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Grade", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            marksTable.addCell(hcell);

            marksTable.addCell(String.valueOf(getSubjectMark(studentMarks, "Hindi")));
            marksTable.addCell(String.valueOf(getSubjectMark(studentMarks, "English")));
            marksTable.addCell(String.valueOf(getSubjectMark(studentMarks, "Maths")));
            marksTable.addCell(String.valueOf(getSubjectMark(studentMarks, "Science")));
            marksTable.addCell(String.valueOf(getSubjectMark(studentMarks, "Hindi")));
            marksTable.addCell(String.valueOf(getTotalMarks(studentMarks)));
            marksTable.addCell(studentMarks.getGrade());


            PdfWriter.getInstance(document, out);
            document.open();
            document.add(studentTable);
            document.add(marksTable);
            document.close();

        } catch (DocumentException ex) {

            System.out.println("error");
        }

        return out.toByteArray();
    }

    private static Double getSubjectMark(Marks marks, String subject){
        return marks.getSubjectNames()
                .stream()
                .filter(sub -> subject.equals(sub.getSubject()))
                .map(SubjectsDTO::getMark)
                .findFirst()
                .orElse(null);


    }

    private static Double getTotalMarks(Marks marks){
        return marks.getSubjectNames()
                .stream()
                .mapToDouble(SubjectsDTO::getMark)
                .sum();
    }
    public static byte[] createClassWiseReport(List<Student> listStudents, List<Marks> listStudentMarks) {

        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {


            PdfPTable classTable = new PdfPTable(1);
            classTable.setWidthPercentage(60);
            classTable.setWidths(new int[]{27});
            Font headFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
            classTable.addCell(listStudents.get(0).getStudentClass()+" - class report");

            PdfPTable studentTable = new PdfPTable(9);
            studentTable.setWidthPercentage(60);
            studentTable.setWidths(new int[]{3, 3, 3, 3, 3, 3, 3, 3, 3});

            PdfPCell hcell;
            hcell = new PdfPCell(new Phrase("Name", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("RollNumber", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Hindi", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("English", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Maths", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Science", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Social", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Total Marks", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);

            hcell = new PdfPCell(new Phrase("Grade", headFont));
            hcell.setHorizontalAlignment(Element.ALIGN_CENTER);
            studentTable.addCell(hcell);


            for(int i =0;i<listStudents.size();i++) {

                studentTable.addCell(listStudents.get(i).getName());
                studentTable.addCell(listStudents.get(i).getRollNumber());
                studentTable.addCell(String.valueOf(getSubjectMark(listStudentMarks.get(i), "Hindi")));
                studentTable.addCell(String.valueOf(getSubjectMark(listStudentMarks.get(i), "English")));
                studentTable.addCell(String.valueOf(getSubjectMark(listStudentMarks.get(i), "Maths")));
                studentTable.addCell(String.valueOf(getSubjectMark(listStudentMarks.get(i), "Science")));
                studentTable.addCell(String.valueOf(getSubjectMark(listStudentMarks.get(i), "Hindi")));
                studentTable.addCell(String.valueOf(getTotalMarks((listStudentMarks.get(i)))));
                studentTable.addCell(listStudentMarks.get(i).getGrade());

            }

            PdfWriter.getInstance(document, out);
            document.open();
            document.add(classTable);
            document.add(studentTable);

            document.close();

        } catch (DocumentException ex) {
        //ex.printStackTrace();
            System.out.println("error");
        }

        return out.toByteArray();
    }
}

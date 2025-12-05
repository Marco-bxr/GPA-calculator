package com.example.bxrgpa;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class CourseDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "courses.db";
    private static final int DATABASE_VERSION = 9; // incremented after update

    public static final String TABLE_COURSES = "courses";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_CODE = "course_code";
    public static final String COLUMN_FACULTY = "faculty";
    public static final String COLUMN_LEVEL = "level";
    public static final String COLUMN_CREDIT = "credit";


    private static boolean isInserting = false;

    public CourseDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_COURSES + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_CODE + " TEXT NOT NULL, " +
                COLUMN_FACULTY + " TEXT NOT NULL, " +
                COLUMN_LEVEL + " INTEGER NOT NULL, " +
                COLUMN_CREDIT + " INTEGER NOT NULL)";
        db.execSQL(CREATE_TABLE);

        insertFacultyOfComputingCourses(db);
        insertFacultyOfNaturalAndAppliedSciencesCourses(db);
        insertFacultyOfAlliedHealthSciences(db);
        insertFacultyOfSocialAndManagementScience(db);
        insertFacultyOfArtsAndHumanities(db);
    }



    private void insertFacultyOfComputingCourses(SQLiteDatabase db) {
        addCourse(db, "SEN411", "Faculty of Computing", 400, 3);
        addCourse(db, "CSC416", "Faculty of Computing", 400, 3);
        addCourse(db, "CYB411", "Faculty of Computing", 400, 3);
        addCourse(db, "SEN412", "Faculty of Computing", 400, 2);
        addCourse(db, "CYB414", "Faculty of Computing", 400, 3);
        addCourse(db, "CSC413", "Faculty of Computing", 400, 3);
        addCourse(db, "SEN413", "Faculty of Computing", 400, 2);
        addCourse(db, "CSC411", "Faculty of Computing", 400, 3);
        addCourse(db, "CSC415", "Faculty of Computing", 400, 3);
        addCourse(db, "CYB416", "Faculty of Computing", 400, 3);
        addCourse(db, "CSC414", "Faculty of Computing", 400, 2);
        addCourse(db, "SEN414", "Faculty of Computing", 400, 3);
        addCourse(db, "CYB412", "Faculty of Computing", 400, 3);
        addCourse(db, "CYB417", "Faculty of Computing", 400, 3);
        addCourse(db, "CSC412", "Faculty of Computing", 400, 3);
        addCourse(db, "CYB413", "Faculty of Computing", 400, 2);
        addCourse(db, "CYB415", "Faculty of Computing", 400, 3);
        addCourse(db, "SEN415", "Faculty of Computing", 400, 3);
    }

    private void insertFacultyOfNaturalAndAppliedSciencesCourses(SQLiteDatabase db) {
        addCourse(db, "BIO411", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BIO412", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BIO413", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BIO414", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BIO415", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BIO416", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BIO417", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "MCB411", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "MCB412", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "MCB413", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "MCB414", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "MCB415", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "MCB416", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "CHM411", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "CHM412", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "CHM413", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "CHM414", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "CHM415", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "CHM416", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "CHM417", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "CHM418", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BCH411", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BCH412", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BCH413", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BCH414", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BCH415", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BCH416", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BCH417", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BCH418", "Faculty of Natural and Applied Sciences", 400, 3);
        addCourse(db, "BCH419", "Faculty of Natural and Applied Sciences", 400, 3);
    }

    private void insertFacultyOfAlliedHealthSciences(SQLiteDatabase db) {
        addCourse(db, "PHE411", "Faculty of Allied Health Sciences", 400, 3);
        addCourse(db, "PHE412", "Faculty of Allied Health Sciences", 400, 3);
        addCourse(db, "PHE413", "Faculty of Allied Health Sciences", 400, 1);
        addCourse(db, "PHE414", "Faculty of Allied Health Sciences", 400, 3);
        addCourse(db, "PHE415", "Faculty of Allied Health Sciences", 400, 3);
        addCourse(db, "PHE416", "Faculty of Allied Health Sciences", 400, 3);


        addCourse(db, "PHE411", "Faculty of Allied Health Sciences", 300, 3);
        addCourse(db, "PHE412", "Faculty of Allied Health Sciences", 300, 3);
        addCourse(db, "PHE413", "Faculty of Allied Health Sciences", 300, 1);
        addCourse(db, "PHE414", "Faculty of Allied Health Sciences", 300, 3);
        addCourse(db, "PHE415", "Faculty of Allied Health Sciences", 300, 3);
        addCourse(db, "PHE416", "Faculty of Allied Health Sciences", 300, 3);


        addCourse(db, "PHE411", "Faculty of Allied Health Sciences", 200, 3);
        addCourse(db, "PHE412", "Faculty of Allied Health Sciences", 200, 3);
        addCourse(db, "PHE413", "Faculty of Allied Health Sciences", 200, 1);
        addCourse(db, "PHE414", "Faculty of Allied Health Sciences", 200, 3);
        addCourse(db, "PHE415", "Faculty of Allied Health Sciences", 200, 3);
        addCourse(db, "PHE416", "Faculty of Allied Health Sciences", 200, 3);


        addCourse(db, "PHE411", "Faculty of Allied Health Sciences", 100, 3);
        addCourse(db, "PHE412", "Faculty of Allied Health Sciences", 100, 3);
        addCourse(db, "PHE413", "Faculty of Allied Health Sciences", 100, 1);
        addCourse(db, "PHE414", "Faculty of Allied Health Sciences", 100, 3);
        addCourse(db, "PHE415", "Faculty of Allied Health Sciences", 100, 3);
        addCourse(db, "PHE416", "Faculty of Allied Health Sciences", 100, 3);
    }
    private void insertFacultyOfSocialAndManagementScience(SQLiteDatabase db) {
        addCourse(db, "MGT411", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "MGT412", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "MGT413", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "MGT414", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "MGT416", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "MGT417", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "POL411", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "POL412", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "POL413", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "POL414", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "POL415", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "POL416", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "POL417", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "POL418", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "ACC411", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "ACC412", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "ACC413", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "BUS411", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "ACC415", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "ACC416", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "ACC417", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "ACC418", "Faculty Of Social And Management Science", 400, 3);
        addCourse(db, "MAC411", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "MAC412", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "MAC413", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "MAC414", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "MAC415", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "MAC416", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "MAC417", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "MAC418", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "MAC419", "Faculty Of Social And Management Science", 400, 2);
        addCourse(db, "MAC4110", "Faculty Of Social And Management Science", 400, 2);



        addCourse(db, "GST311", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MGT311", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MGT312", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MGT313", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MGT314", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MGT315", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MGT316", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "ACC314", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "POL311", "Faculty Of Social And Management Science", 300, 3);
        addCourse(db, "POL312", "Faculty Of Social And Management Science", 300, 3);
        addCourse(db, "POL313", "Faculty Of Social And Management Science", 300, 3);
        addCourse(db, "POL314", "Faculty Of Social And Management Science", 300, 3);
        addCourse(db, "POL315", "Faculty Of Social And Management Science", 300, 3);
        addCourse(db, "POL316", "Faculty Of Social And Management Science", 300, 3);
        addCourse(db, "POL317", "Faculty Of Social And Management Science", 300, 3);
        addCourse(db, "ACC311", "Faculty Of Social And Management Science", 300, 3);
        addCourse(db, "ACC312", "Faculty Of Social And Management Science", 300, 3);
        addCourse(db, "ACC313", "Faculty Of Social And Management Science", 300, 3);
        addCourse(db, "ACC314", "Faculty Of Social And Management Science", 300, 3);
        addCourse(db, "ACC315", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "ENT312", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MCM311", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MCM312", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MCM313", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MCM314", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MCM315", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MCM316", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MCM317", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MCM318", "Faculty Of Social And Management Science", 300, 2);
        addCourse(db, "MCM319", "Faculty Of Social And Management Science", 300, 2);





        addCourse(db, "FSM211", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "BFN216", "Faculty Of Social And Management Science", 200, 3);
        addCourse(db, "ACC212", "Faculty Of Social And Management Science", 200, 3);
        addCourse(db, "BAF212", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "MGT215", "Faculty Of Social And Management Science", 200, 3);
        addCourse(db, "GST211", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "MCM211", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "MCM212", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "MCM213", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "MCM214", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "MCM215", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "MCM216", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "MCM217", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "MCM218", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "FSS211", "Faculty Of Social And Management Science", 200, 2);





        addCourse(db, "GST111", "Faculty Of Social And Management Science", 100, 2);
        addCourse(db, "MGT111", "Faculty Of Social And Management Science", 100, 2);
        addCourse(db, "CSM111", "Faculty Of Social And Management Science", 100, 2);
        addCourse(db, "ACC111", "Faculty Of Social And Management Science", 100, 3);
        addCourse(db, "ACC113", "Faculty Of Social And Management Science", 100, 3);
        addCourse(db, "SOS111", "Faculty Of Social And Management Science", 100, 2);
        addCourse(db, "ECN111", "Faculty Of Social And Management Science", 100, 3);
        addCourse(db, "POL111", "Faculty Of Social And Management Science", 100, 2);
        addCourse(db, "MCM111", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "MCM112", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "MCM113", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "FSS111", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "PSY111", "Faculty Of Social And Management Science", 200, 2);
        addCourse(db, "SOC111", "Faculty Of Social And Management Science", 200, 2);

    }

    private void insertFacultyOfArtsAndHumanities(SQLiteDatabase db) {
        // Placeholders for future faculties
    }

    /** ---------------- Course Utility Methods ---------------- **/

    private void addCourse(SQLiteDatabase db, String code, String faculty, int level, int credit) {
        if (!courseExists(db, code, faculty, level)) {
            ContentValues values = new ContentValues();
            values.put(COLUMN_CODE, code);
            values.put(COLUMN_FACULTY, faculty);
            values.put(COLUMN_LEVEL, level);
            values.put(COLUMN_CREDIT, credit);
            db.insert(TABLE_COURSES, null, values);
        }
    }

    private boolean courseExists(SQLiteDatabase db, String code, String faculty, int level) {
        Cursor cursor = db.query(
                TABLE_COURSES,
                new String[]{COLUMN_ID},
                COLUMN_CODE + "=? AND " + COLUMN_FACULTY + "=? AND " + COLUMN_LEVEL + "=?",
                new String[]{code, faculty, String.valueOf(level)},
                null, null, null
        );
        boolean exists = (cursor != null && cursor.getCount() > 0);
        if (cursor != null) cursor.close();
        return exists;
    }

    /** ✅ Prevents duplicate and rapid inserts **/
    public synchronized void addCourseRuntime(String code, String faculty, int level, int credit) {
        if (isInserting) return; // prevents double tap
        isInserting = true;

        SQLiteDatabase db = this.getWritableDatabase();
        addCourse(db, code, faculty, level, credit);
        db.close();

        // Release lock after short delay (simulating debounce)
        new Thread(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException ignored) {}
            isInserting = false;
        }).start();
    }

    /** ✅ Get list of courses for a faculty + level **/
    public List<String> getCoursesByFacultyAndLevel(String faculty, int level) {
        List<String> results = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_COURSES,
                new String[]{COLUMN_CODE, COLUMN_CREDIT},
                COLUMN_FACULTY + "=? AND " + COLUMN_LEVEL + "=?",
                new String[]{faculty, String.valueOf(level)},
                null, null,
                COLUMN_CODE + " ASC"
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String code = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CODE));
                int credit = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_CREDIT));
                results.add(code + " (" + credit + ")");
            } while (cursor.moveToNext());
            cursor.close();
        }

        db.close();
        return results;
    }

    /** ✅ Get credit unit for a selected course (from spinner text) **/
    public int getCreditForCourse(String courseText) {
        if (courseText == null) return 0;

        // Extract the course code (before brackets or spaces)
        String courseCode = courseText.trim();
        int spaceIdx = courseCode.indexOf(' ');
        int parenIdx = courseCode.indexOf('(');
        int cutIdx = -1;

        if (spaceIdx > 0) cutIdx = spaceIdx;
        if (parenIdx > 0 && (cutIdx == -1 || parenIdx < cutIdx)) cutIdx = parenIdx;
        if (cutIdx != -1) {
            courseCode = courseCode.substring(0, cutIdx).trim();
        }

        int credit = 0;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.query(
                    TABLE_COURSES,
                    new String[]{COLUMN_CREDIT},
                    COLUMN_CODE + "=?",
                    new String[]{courseCode},
                    null, null, null
            );
            if (cursor != null && cursor.moveToFirst()) {
                credit = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_CREDIT));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return credit;
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COURSES);
        onCreate(db);
    }
}

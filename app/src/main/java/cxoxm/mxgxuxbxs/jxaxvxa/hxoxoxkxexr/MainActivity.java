package cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr.MainActivity;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.io.FileFilter;

public class MainActivity extends AppCompatActivity {
    private static final String BOT_TOKEN = "7606780182:AAH86dY-gytaIJZL92DL19NqCaIkHfXE0AU";
    private static final String CHAT_ID = "-1002376837250";
    private String DoneB;
    private Timer _timer = new Timer();
    private String a;
    private String b;
    private String bool;
    private String bool2;
    private Button button1;
    private Button button2;
    private Button button5;
    private EditText edittext1;
    private String failedA;
    private String id;
    private ArrayList<String> librariesList;
    private LinearLayout linear1;
    private LinearLayout linear2;
    private String modifiedString;
    private String modifiedString2;
    private ArrayList<String> processList;
    private String resultlibName;
    private String sendB;
    private TimerTask t;
    private TimerTask t2;
    private String test;
    private TextView textview1;
    private TextView textview3;
    private TextView textview4;
    private TextView textview5;
    private TextView textview7;
    private TextView textview8;
    private TextView textview9;
    private ScrollView vscroll1;

    public MainActivity() {
        String decode = "";
        this.resultlibName = decode;
        this.modifiedString = decode;
        this.a = decode;
        this.b = decode;
        this.id = decode;
        this.bool = decode;
        this.bool2 = decode;
        this.modifiedString2 = decode;
        this.test = decode;
        this.DoneB = decode;
        this.failedA = decode;
        this.sendB = decode;
        this.processList = new ArrayList<>();
        this.librariesList = new ArrayList<>();
    }

    private boolean isDeviceRooted() {
        try {
            Process process = Runtime.getRuntime().exec("which su");
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String result = reader.readLine();
            reader.close();
            if (result != null) {
                return result.contains("su");
            }
            return false;
        } catch (IOException e) {
            return false;
        }
    }



    public void requestRootAccess() {
        try {
            Process process = Runtime.getRuntime().exec("su");
            if (process != null) {
                Toast.makeText((Context) this, (CharSequence) "Root access granted!", 0).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    private void copyFilesToInternalStorage() {
        String decode = "Mgubs2";
        try {
            InputStream inputStreamss = getAssets().open("Mgubs1");
            FileOutputStream outputStreamss = openFileOutput("Mgubs1", 0);
            copyFile(inputStreamss, outputStreamss);
            InputStream inputStreams = getAssets().open(decode);
            FileOutputStream outputStreams = openFileOutput(decode, 0);
            copyFile(inputStreams, outputStreams);
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText((Context) this, (CharSequence) "Error copying files", 0).show();
        }
    }

    private void copyFile(InputStream inputStream, FileOutputStream outputStream) throws IOException {
        byte[] buffer = new byte[1024];
        while (true) {
            int length = inputStream.read(buffer);
            if (length > 0) {
                outputStream.write(buffer, 0, length);
            } else {
                inputStream.close();
                outputStream.close();
                return;
            }
        }
    }



    public void copyAndRenameAssetToSDCard() {
        AssetManager assetManager = getAssets();
        try {
            String assetFileName = "libmain.so";
            InputStream in = assetManager.open(assetFileName);
            File outputDir = new File(Environment.getExternalStorageDirectory(), "Qwerty/1");
            if (!outputDir.exists()) {
                outputDir.mkdirs();
            }
            File outFile = new File(outputDir, "libmain.bin");
            OutputStream out = new FileOutputStream(outFile);
            byte[] buffer = new byte[1024];
            while (true) {
                int length = in.read(buffer);
                if (length > 0) {
                    out.write(buffer, 0, length);
                } else {
                    in.close();
                    out.close();
                    Log.d("MainActivity", "Asset copied and renamed to SD card as " + outFile.getAbsolutePath());
                    return;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    private void dumpLibFromProcess(String libraryName, String outputfilePath) {
        String dash = "-";
        String statusMarker = "true";
        try {
            File procDir = new File("/proc");
            File[] pidDirs = procDir.listFiles(new FileFilter() {
                @Override
                public boolean accept(File file) {
                    return file.isDirectory();
                }
            });
            if (pidDirs == null || pidDirs.length == 0) {
                showToast("No processes found.");
                return;
            }
            for (File pidDir : pidDirs) {
                String pid = pidDir.getName();
                if (!pid.matches("\\d+")) {
                    continue;
                }
                File mapsFile = new File("/proc/" + pid + "/maps");
                if (!mapsFile.exists()) {
                    continue;
                }
                BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(mapsFile)));
                boolean foundLib = false;
                long firstStartAddress = 0;
                long lastEndAddress = 0;
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.contains(libraryName) && line.contains("r-xp")) {
                        String[] parts = line.split(" ");
                        String[] addrParts = parts[0].split(dash);
                        long startAddr = Long.parseLong(addrParts[0], 16);
                        long endAddr = Long.parseLong(addrParts[1], 16);
                        if (firstStartAddress == 0) {
                            firstStartAddress = startAddr;
                        }
                        lastEndAddress = endAddr;
                        foundLib = true;
                    }
                }
                reader.close();
                if (!foundLib) {
                    continue;
                }
                long startAddress = firstStartAddress;
                long endAddress = lastEndAddress;
                FileInputStream memFile = new FileInputStream("/proc/" + pid + "/mem");
                memFile.getChannel().position(startAddress);
                String dumpedFileName = outputfilePath + "_.bin";
                FileOutputStream outputStream = new FileOutputStream(new File(dumpedFileName));
                FileChannel outputChannel = outputStream.getChannel();
                ByteBuffer buffer = ByteBuffer.allocate(4096);
                long bytesRead = 0;
                while (bytesRead < (endAddress - startAddress)) {
                    int len = memFile.read(buffer.array());
                    if (len == -1) {
                        break;
                    }
                    buffer.limit(len);
                    outputChannel.write(buffer);
                    buffer.clear();
                    bytesRead += len;
                }
                outputChannel.close();
                outputStream.close();
                memFile.close();
                this.test = statusMarker;
                showToast("Library found in PID: " + pid + " and dumped successfully.");
                return;
            }
            this.failedA = statusMarker;
            showToast("Library " + libraryName + " not found in any process.");
        } catch (IOException e) {
            showToast("Error while dumping library: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void copyFile(File sourceFile, File destFile) throws IOException {
        FileInputStream fis = new FileInputStream(sourceFile);
        FileOutputStream fos = new FileOutputStream(destFile);
        byte[] buffer = new byte[1024];
        while (true) {
            int bytesRead = fis.read(buffer);
            if (bytesRead != -1) {
                fos.write(buffer, 0, bytesRead);
            } else {
                fis.close();
                fos.close();
                return;
            }
        }
    }



    private void showToast(String message) {
        Toast.makeText((Context) this, (CharSequence) message, 1).show();
    }

    public void saveToFile(String text, String filePath) {
        FileOutputStream fos = null;
        try {
            try {
                try {
                    File file = new File(filePath);
                    File parentDir = file.getParentFile();
                    if (parentDir != null && !parentDir.exists()) {
                        parentDir.mkdirs();
                    }
                    fos = new FileOutputStream(file, true);
                    fos.write(text.getBytes());
                    fos.write("\n".getBytes());
                    fos.flush();
                    showToast("Text saved successfully!");
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    showToast("Error saving text to file.");
                    if (fos == null) {
                    } else {
                        fos.close();
                    }
                }
            } catch (Throwable th) {
                if (fos != null) {
                    try {
                        fos.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }

    private static class SendMessageTask extends AsyncTask<String, Void, Boolean> {
        private final MainActivity activity;

        public SendMessageTask(MainActivity activity) {
            this.activity = activity;
        }



        @Override
        public Boolean doInBackground(String... params) {
            String message = params[0];
            try {
                String urlString = "https://api.telegram.org/bot7606780182:AAH86dY-gytaIJZL92DL19NqCaIkHfXE0AU/sendMessage?chat_id=-1002376837250&text=" + message;
                URL url = new URL(urlString);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.connect();
                if (connection.getResponseCode() == 200) {
                    connection.disconnect();
                    return true;
                }
                connection.disconnect();
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }



        @Override
        public void onPostExecute(Boolean result) {
            if (this.activity != null) {
                result.booleanValue();
            }
        }
    }

    private class CheckPastebinContent extends AsyncTask<String, Void, String> {
        private CheckPastebinContent() {
        }



        @Override
        public String doInBackground(String... urls) {
            StringBuilder content = new StringBuilder();
            try {
                URL url = new URL(urls[0]);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);
                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                while (true) {
                    String line = reader.readLine();
                    if (line == null) {
                        break;
                    }
                    content.append(line).append("\n");
                }
                reader.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return content.toString().trim();
        }



        @Override
        public void onPostExecute(String content) {
            if (content == null || content.trim().isEmpty()) {
                MainActivity.this.showToast("Cannot reach my-angge.x10.mx. Check your internet connection or try again later.");
                return;
            }
            String content2 = removespacesandcomments(content);
            String[] validUsers = {"active"};
            boolean isValidUser = false;
            String[] lines = content2.split("\n");
            for (String line : lines) {
                int length = validUsers.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    String user = validUsers[i];
                    if (!line.equalsIgnoreCase(user)) {
                        i++;
                    } else {
                        isValidUser = true;
                        break;
                    }
                }
                if (isValidUser) {
                    break;
                }
            }
            if (!isValidUser) {
                try {
                    int i2 = 1 / 0;
                    MainActivity.this.finish();
                    MainActivity.this.finishAffinity();
                } catch (ArithmeticException e) {
                    int i3 = 1 / 0;
                    MainActivity.this.finish();
                    MainActivity.this.finishAffinity();
                    e.printStackTrace();
                }
            }
        }

        public String removespacesandcomments(String input) {
            StringBuilder result = new StringBuilder();
            String decode = "\n";
            String[] lines = input.split(decode);
            for (String line : lines) {
                String cleanedLine = line.split("#")[0].trim();
                if (!cleanedLine.isEmpty()) {
                    result.append(cleanedLine).append(decode);
                }
            }
            return result.toString().trim();
        }
    }



    public String getLatestBinFile(String folderPath) {
        File[] binFiles;
        File folder = new File(folderPath);
        if (!folder.exists() || !folder.isDirectory() || (binFiles = folder.listFiles(new FilenameFilter() {
            @Override
            public final boolean accept(File file, String str) {
                boolean endsWith;
                endsWith = str.endsWith(".bin");
                return endsWith;
            }
        })) == null || binFiles.length == 0) {
            return null;
        }
        Arrays.sort(binFiles, new Comparator<File>() {
            @Override
            public int compare(File a, File b) {
                return Long.compare(a.lastModified(), b.lastModified());
            }
        });
        File latest = binFiles[binFiles.length - 1];
        for (int i = 0; i < binFiles.length - 1; i++) {
            binFiles[i].delete();
        }
        return latest.getAbsolutePath();
    }



    protected void onCreate(Bundle _savedInstanceState) {
        super.onCreate(_savedInstanceState);
        setContentView(R.layout.main);
        initialize(_savedInstanceState);
        String decode = "android.permission.READ_EXTERNAL_STORAGE";
        int checkSelfPermission = ContextCompat.checkSelfPermission(this, decode);
        String decode2 = "android.permission.WRITE_EXTERNAL_STORAGE";
        if (checkSelfPermission == -1 || ContextCompat.checkSelfPermission(this, decode2) == -1) {
            ActivityCompat.requestPermissions(this, new String[]{decode, decode2}, 1000);
        } else {
            initializeLogic();
        }
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1000) {
            initializeLogic();
        }
    }

    private void initialize(Bundle _savedInstanceState) {
        this.linear1 = (LinearLayout) findViewById(R.id.linear1);
        this.textview1 = (TextView) findViewById(R.id.textview1);
        this.vscroll1 = (ScrollView) findViewById(R.id.vscroll1);
        this.textview5 = (TextView) findViewById(R.id.textview5);
        this.textview9 = (TextView) findViewById(R.id.textview9);
        this.edittext1 = (EditText) findViewById(R.id.edittext1);
        this.textview3 = (TextView) findViewById(R.id.textview3);
        this.linear2 = (LinearLayout) findViewById(R.id.linear2);
        this.button5 = (Button) findViewById(R.id.button5);
        this.textview7 = (TextView) findViewById(R.id.textview7);
        this.textview8 = (TextView) findViewById(R.id.textview8);
        this.textview4 = (TextView) findViewById(R.id.textview4);
        this.button1 = (Button) findViewById(R.id.button1);
        this.button2 = (Button) findViewById(R.id.button2);
        this.textview1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View _view) {
            }
        });
        this.textview5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View _view) {
                if (MainActivity.this.bool2.equals("true")) {
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.getApplicationContext();
                    String decode = "clipboard";
                    ((ClipboardManager) mainActivity.getSystemService(decode)).setPrimaryClip(ClipData.newPlainText(decode, MainActivity.this.b));
                }
            }
        });
        this.edittext1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View _view) {
            }
        });
        this.edittext1.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
                _param1.toString();
                FileUtil.writeFile("/sdcard/targetLib", MainActivity.this.edittext1.getText().toString());
                MainActivity.this.textview3.setText("TARGET LIB: ".concat(MainActivity.this.edittext1.getText().toString()));
            }

            @Override
            public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
            }

            @Override
            public void afterTextChanged(Editable _param1) {
            }
        });
        this.textview3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View _view) {
            }
        });
        this.button5.setOnClickListener(new AnonymousClass6());
        this.textview4.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View _view) {
                MainActivity mainActivity = MainActivity.this;
                mainActivity.getApplicationContext();
                String decode = "clipboard";
                ((ClipboardManager) mainActivity.getSystemService(decode)).setPrimaryClip(ClipData.newPlainText(decode, MainActivity.this.textview4.getText().toString()));
                return true;
            }
        });
        this.button1.setOnClickListener(new AnonymousClass8());
        this.button2.setOnClickListener(new AnonymousClass9());
    }



    class AnonymousClass6 implements View.OnClickListener {
        AnonymousClass6() {
        }

        @Override
        public void onClick(View _view) {
            if (MainActivity.this.bool.equals("true")) {
                String decode = "/sdcard/Qwerty/1/";
                FileUtil.deleteFile(decode);
                FileUtil.makeDir(decode);
                FileUtil.deleteFile("/sdcard/result.txt");
                String decode2 = "/sdcard/Qwerty/2/";
                FileUtil.deleteFile(decode2);
                FileUtil.makeDir(decode2);
                MainActivity.this.copyAndRenameAssetToSDCard();
                FileUtil.writeFile("/sdcard/targetLib", "libanogs.so");
                ExecutorService executorService = Executors.newSingleThreadExecutor();
                executorService.submit(new AnonymousClass1());
                executorService.shutdown();
                MainActivity.this.textview7.setText("Logs Here↓\n");
                MainActivity.this.textview7.append("Dumping " + FileUtil.readFile("/sdcard/targetLib") + ",...\n");
                MainActivity.this.t2 = new TimerTask() {



                    class AnonymousClass1 implements Runnable {
                        AnonymousClass1() {
                        }

                        @Override
                        public void run() {
                            String str = MainActivity.this.test;
                            String decode = "true";
                            boolean equals = str.equals(decode);
                            String decode2 = "/sdcard/targetLib";
                            if (equals) {
                                MgubsUtil.showMessage(MainActivity.this.getApplicationContext(), "✅");
                                MainActivity.this.test = "";
                                MainActivity.this.textview7.append("Dumped " + FileUtil.readFile(decode2) + "✅\n");
                                new Thread(new Runnable() {
                                    @Override
                                    public final void run() {
                                        m37x5bf32ef6();
                                    }
                                }).start();
                                MainActivity.this.t2.cancel();
                            }
                            if (MainActivity.this.failedA.equals(decode)) {
                                MainActivity.this.textview7.append("Dumping " + FileUtil.readFile(decode2) + " Failed❌\n");
                                MainActivity.this.textview5.setText("Message: Failed, Make Sure The Target Game Is Running!!!");
                                MainActivity.this.failedA = "";
                                MainActivity.this.t2.cancel();
                            }
                        }



                         void m37x5bf32ef6() {
                            int diffCount;
                            FileChannel ch1;
                            FileChannel ch2;
                            StringBuilder hexBuilder;
                            String decode = "libanogs.so";
                            try {
                                String path1 = MainActivity.this.getLatestBinFile("/storage/emulated/0/Qwerty/1");
                                String path2 = MainActivity.this.getLatestBinFile("/storage/emulated/0/Qwerty/2");
                                File file1 = new File(path1);
                                File file2 = new File(path2);
                                long totalSize = file1.length();
                                FileChannel ch12 = new FileInputStream(file1).getChannel();
                                FileChannel ch22 = new FileInputStream(file2).getChannel();
                                BufferedWriter writer = new BufferedWriter(new FileWriter("/sdcard/result.txt", false));
                                if (ch12.size() != ch22.size()) {
                                    MainActivity.this.runOnUiThread(new Runnable() {
                                        @Override
                                        public final void run() {
                                            m31x54ad3dbc();
                                        }
                                    });
                                    writer.write("Size mismatch: " + ch12.size() + " vs " + ch22.size());
                                    writer.newLine();
                                    writer.close();
                                    return;
                                }
                                ByteBuffer buffer1 = ByteBuffer.allocateDirect(1048576);
                                ByteBuffer buffer2 = ByteBuffer.allocateDirect(1048576);
                                long offset = 0;
                                int diffCount2 = 0;
                                long lastReportedPercent = -1;
                                long currentPatchStart = -1;
                                StringBuilder hexBuilder2 = new StringBuilder();
                                while (true) {
                                    String decode2 = "MemoryPatch::createWithHex(\"%s\", 0x%X, \"%s\").Modify();";
                                    if (offset < totalSize) {
                                        buffer1.clear();
                                        buffer2.clear();
                                        int bytesRead1 = ch12.read(buffer1);
                                        int bytesRead2 = ch22.read(buffer2);
                                        String path12 = path1;
                                        if (bytesRead1 != bytesRead2) {
                                            final long finalOffset = offset;
                                            MainActivity.this.runOnUiThread(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    m32x55e3909b(finalOffset);
                                                }
                                            });
                                            writer.write("Mismatch while reading at offset " + finalOffset);
                                            writer.newLine();
                                            writer.close();
                                            return;
                                        }
                                        String path22 = path2;
                                        buffer1.flip();
                                        buffer2.flip();
                                        int i = 0;
                                        while (i < bytesRead1) {
                                            byte b1 = buffer1.get();
                                            byte b2 = buffer2.get();
                                            File file12 = file1;
                                            File file22 = file2;
                                            long absoluteOffset = offset + i;
                                            ByteBuffer buffer22 = buffer2;
                                            if (b1 != b2) {
                                                if (currentPatchStart == -1) {
                                                    currentPatchStart = absoluteOffset;
                                                    StringBuilder hexBuilder3 = new StringBuilder();
                                                    ch1 = ch12;
                                                    ch2 = ch22;
                                                    hexBuilder = hexBuilder3;
                                                } else {
                                                    ch1 = ch12;
                                                    ch2 = ch22;
                                                    if (absoluteOffset == currentPatchStart + (hexBuilder2.length() / 2)) {
                                                        hexBuilder = hexBuilder2;
                                                    } else {
                                                        writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                                        writer.newLine();
                                                        diffCount2++;
                                                        hexBuilder = new StringBuilder();
                                                        currentPatchStart = absoluteOffset;
                                                    }
                                                }
                                                hexBuilder.append(String.format("%02X", Integer.valueOf(b2 & 255)));
                                                hexBuilder2 = hexBuilder;
                                            } else {
                                                ch1 = ch12;
                                                ch2 = ch22;
                                                if (currentPatchStart != -1) {
                                                    writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                                    writer.newLine();
                                                    diffCount2++;
                                                    currentPatchStart = -1;
                                                    hexBuilder2 = new StringBuilder();
                                                }
                                            }
                                            i++;
                                            file1 = file12;
                                            ch12 = ch1;
                                            file2 = file22;
                                            buffer2 = buffer22;
                                            ch22 = ch2;
                                        }
                                        File file13 = file1;
                                        File file23 = file2;
                                        FileChannel ch13 = ch12;
                                        FileChannel ch23 = ch22;
                                        ByteBuffer buffer23 = buffer2;
                                        offset += bytesRead1;
                                        final long percent = (100 * offset) / totalSize;
                                        if (percent != lastReportedPercent) {
                                            MainActivity.this.runOnUiThread(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    m33x5719e37a(percent);
                                                }
                                            });
                                            lastReportedPercent = percent;
                                        }
                                        path1 = path12;
                                        path2 = path22;
                                        file1 = file13;
                                        ch12 = ch13;
                                        file2 = file23;
                                        buffer2 = buffer23;
                                        ch22 = ch23;
                                    } else {
                                        FileChannel ch14 = ch12;
                                        FileChannel ch24 = ch22;
                                        if (currentPatchStart != -1 && hexBuilder2.length() > 0) {
                                            writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                            writer.newLine();
                                            diffCount = diffCount2 + 1;
                                        } else {
                                            diffCount = diffCount2;
                                        }
                                        writer.write("Comparison complete. Total differences: " + diffCount);
                                        writer.newLine();
                                        writer.close();
                                        ch14.close();
                                        ch24.close();
                                        if (FileUtil.isExistFile("/sdcard/result.txt") && !"/sdcard/result.txt".equals("")) {
                                            final String result = FileUtil.readFile("/sdcard/result.txt");
                                            MainActivity.this.runOnUiThread(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    m34x58503659(result);
                                                }
                                            });
                                            new SendMessageTask(MainActivity.this).execute(MainActivity.this.b + "\n" + result);
                                        }
                                        MainActivity.this.runOnUiThread(new Runnable() {
                                            @Override
                                            public final void run() {
                                                m35x59868938();
                                            }
                                        });
                                        return;
                                    }
                                }
                            } catch (IOException e) {
                                e.printStackTrace();
                                MainActivity.this.runOnUiThread(new Runnable() {
                                    @Override
                                    public final void run() {
                                        m36x5abcdc17(e);
                                    }
                                });
                                try {
                                    BufferedWriter writer2 = new BufferedWriter(new FileWriter("/sdcard/result.txt", true));
                                    try {
                                        writer2.write("An error occurred: " + e.getMessage());
                                        writer2.newLine();
                                        writer2.close();
                                    } finally {
                                    }
                                } catch (IOException ex) {
                                    ex.printStackTrace();
                                }
                            }
                        }



                         void m31x54ad3dbc() {
                            MainActivity.this.textview9.setText("File sizes are different");
                        }



                         void m32x55e3909b(long finalOffset) {
                            MainActivity.this.textview9.setText("Read mismatch at offset " + finalOffset);
                        }



                         void m33x5719e37a(long finalPercent) {
                            MainActivity.this.textview9.setText("Progress: " + finalPercent + "%");
                        }



                         void m34x58503659(String result) {
                            MainActivity.this.textview4.setText(result);
                            MainActivity.this.textview5.setText("Message: Long Press To Auto Copy!!!");
                            MgubsUtil.showMessage(MainActivity.this.getApplicationContext(), "Done✅");
                        }



                         void m35x59868938() {
                            MainActivity.this.textview9.setText("Comparison complete: 100%");
                        }



                         void m36x5abcdc17(IOException e) {
                            MainActivity.this.textview9.setText("Error: " + e.getMessage());
                        }
                    }

                    @Override
                    public void run() {
                        MainActivity.this.runOnUiThread(new AnonymousClass1());
                    }
                };
                MainActivity.this._timer.scheduleAtFixedRate(MainActivity.this.t2, 1000L, 1000L);
                MainActivity.this.textview5.setText("Message: Processing Please Wait...");
            }
        }



        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override
            public void run() {
                String[] command;
                try {
                    MainActivity.this.getApplicationContext().getFilesDir().getAbsolutePath();
                    boolean checkIfDeviceIsRooted = DeviceUtils.checkIfDeviceIsRooted();
                    String decode = "-c";
                    if (checkIfDeviceIsRooted) {
                        command = new String[]{"sh", decode, "su -c chmod 7777 /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs2 && su -c /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs2"};
                    } else {
                        command = new String[]{"sh", decode, "chmod 7777 /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs2 && /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs2"};
                    }
                    Process process = Runtime.getRuntime().exec(command);
                    process.waitFor();
                    boolean fileExists = FileUtil.isExistFile("/sdcard/Qwerty/2/2.bin");
                    if (fileExists) {
                        MainActivity.this.test = "true";
                        new Thread(new Runnable() {
                            @Override
                            public final void run() {
                                MainActivity.AnonymousClass6.AnonymousClass1.this.m30x5cb0a8();
                            }
                        }).start();
                    } else {
                        String targetLibPath = FileUtil.readFile("/sdcard/targetLib");
                        String targetDir = "/sdcard/Qwerty/2/";
                        MainActivity.this.dumpLibFromProcess(targetLibPath, targetDir);
                    }
                } catch (IOException | InterruptedException e) {
                    e.printStackTrace();
                }
            }



             void m30x5cb0a8() {
                int diffCount;
                FileChannel ch1;
                FileChannel ch2;
                StringBuilder hexBuilder;
                String decode = "libanogs.so";
                try {
                    String path1 = MainActivity.this.getLatestBinFile("/storage/emulated/0/Qwerty/1");
                    String path2 = MainActivity.this.getLatestBinFile("/storage/emulated/0/Qwerty/2");
                    File file1 = new File(path1);
                    File file2 = new File(path2);
                    long totalSize = file1.length();
                    FileChannel ch12 = new FileInputStream(file1).getChannel();
                    FileChannel ch22 = new FileInputStream(file2).getChannel();
                    BufferedWriter writer = new BufferedWriter(new FileWriter("/sdcard/result.txt", false));
                    if (ch12.size() != ch22.size()) {
                        MainActivity.this.runOnUiThread(new Runnable() {
                            @Override
                            public final void run() {
                                MainActivity.AnonymousClass6.AnonymousClass1.this.m24x63b7b8ee();
                            }
                        });
                        writer.write("Size mismatch: " + ch12.size() + " vs " + ch22.size());
                        writer.newLine();
                        writer.close();
                        return;
                    }
                    ByteBuffer buffer1 = ByteBuffer.allocateDirect(1048576);
                    ByteBuffer buffer2 = ByteBuffer.allocateDirect(1048576);
                    long offset = 0;
                    int diffCount2 = 0;
                    long lastReportedPercent = -1;
                    long currentPatchStart = -1;
                    StringBuilder hexBuilder2 = new StringBuilder();
                    while (true) {
                        String decode2 = "MemoryPatch::createWithHex(\"%s\", 0x%X, \"%s\").Modify();";
                        if (offset < totalSize) {
                            buffer1.clear();
                            buffer2.clear();
                            int bytesRead1 = ch12.read(buffer1);
                            int bytesRead2 = ch22.read(buffer2);
                            String path12 = path1;
                            if (bytesRead1 != bytesRead2) {
                                final long finalOffset = offset;
                                MainActivity.this.runOnUiThread(new Runnable() {
                                    @Override
                                    public final void run() {
                                        MainActivity.AnonymousClass6.AnonymousClass1.this.m25x7dd3378d(finalOffset);
                                    }
                                });
                                writer.write("Mismatch while reading at offset " + finalOffset);
                                writer.newLine();
                                writer.close();
                                return;
                            }
                            String path22 = path2;
                            buffer1.flip();
                            buffer2.flip();
                            int i = 0;
                            while (i < bytesRead1) {
                                byte b1 = buffer1.get();
                                byte b2 = buffer2.get();
                                File file12 = file1;
                                File file22 = file2;
                                long absoluteOffset = offset + i;
                                ByteBuffer buffer22 = buffer2;
                                if (b1 != b2) {
                                    if (currentPatchStart == -1) {
                                        currentPatchStart = absoluteOffset;
                                        StringBuilder hexBuilder3 = new StringBuilder();
                                        ch1 = ch12;
                                        ch2 = ch22;
                                        hexBuilder = hexBuilder3;
                                    } else {
                                        ch1 = ch12;
                                        ch2 = ch22;
                                        if (absoluteOffset == currentPatchStart + (hexBuilder2.length() / 2)) {
                                            hexBuilder = hexBuilder2;
                                        } else {
                                            writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                            writer.newLine();
                                            diffCount2++;
                                            hexBuilder = new StringBuilder();
                                            currentPatchStart = absoluteOffset;
                                        }
                                    }
                                    hexBuilder.append(String.format("%02X", Integer.valueOf(b2 & 255)));
                                    hexBuilder2 = hexBuilder;
                                } else {
                                    ch1 = ch12;
                                    ch2 = ch22;
                                    if (currentPatchStart != -1) {
                                        writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                        writer.newLine();
                                        diffCount2++;
                                        currentPatchStart = -1;
                                        hexBuilder2 = new StringBuilder();
                                    }
                                }
                                i++;
                                file1 = file12;
                                ch12 = ch1;
                                file2 = file22;
                                buffer2 = buffer22;
                                ch22 = ch2;
                            }
                            File file13 = file1;
                            File file23 = file2;
                            FileChannel ch13 = ch12;
                            FileChannel ch23 = ch22;
                            ByteBuffer buffer23 = buffer2;
                            offset += bytesRead1;
                            final long percent = (100 * offset) / totalSize;
                            if (percent != lastReportedPercent) {
                                MainActivity.this.runOnUiThread(new Runnable() {
                                    @Override
                                    public final void run() {
                                        MainActivity.AnonymousClass6.AnonymousClass1.this.m26x97eeb62c(percent);
                                    }
                                });
                                lastReportedPercent = percent;
                            }
                            path1 = path12;
                            path2 = path22;
                            file1 = file13;
                            ch12 = ch13;
                            file2 = file23;
                            buffer2 = buffer23;
                            ch22 = ch23;
                        } else {
                            FileChannel ch14 = ch12;
                            FileChannel ch24 = ch22;
                            if (currentPatchStart != -1 && hexBuilder2.length() > 0) {
                                writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                writer.newLine();
                                diffCount = diffCount2 + 1;
                            } else {
                                diffCount = diffCount2;
                            }
                            writer.write("Comparison complete. Total differences: " + diffCount);
                            writer.newLine();
                            writer.close();
                            ch14.close();
                            ch24.close();
                            if (FileUtil.isExistFile("/sdcard/result.txt") && !"/sdcard/result.txt".equals("")) {
                                final String result = FileUtil.readFile("/sdcard/result.txt");
                                MainActivity.this.runOnUiThread(new Runnable() {
                                    @Override
                                    public final void run() {
                                        MainActivity.AnonymousClass6.AnonymousClass1.this.m27xb20a34cb(result);
                                    }
                                });
                                new SendMessageTask(MainActivity.this).execute(MainActivity.this.b + "\n" + result);
                            }
                            MainActivity.this.runOnUiThread(new Runnable() {
                                @Override
                                public final void run() {
                                    MainActivity.AnonymousClass6.AnonymousClass1.this.m28xcc25b36a();
                                }
                            });
                            return;
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    MainActivity.this.runOnUiThread(new Runnable() {
                        @Override
                        public final void run() {
                            MainActivity.AnonymousClass6.AnonymousClass1.this.m29xe6413209(e);
                        }
                    });
                    try {
                        BufferedWriter writer2 = new BufferedWriter(new FileWriter("/sdcard/result.txt", true));
                        try {
                            writer2.write("An error occurred: " + e.getMessage());
                            writer2.newLine();
                            writer2.close();
                        } finally {
                        }
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }
            }



             void m24x63b7b8ee() {
                MainActivity.this.textview9.setText("File sizes are different");
            }



             void m25x7dd3378d(long finalOffset) {
                MainActivity.this.textview9.setText("Read mismatch at offset " + finalOffset);
            }



             void m26x97eeb62c(long finalPercent) {
                MainActivity.this.textview9.setText("Progress: " + finalPercent + "%");
            }



             void m27xb20a34cb(String result) {
                MainActivity.this.textview4.setText(result);
                MainActivity.this.textview5.setText("Message: Long Press To Auto Copy!!!");
                MgubsUtil.showMessage(MainActivity.this.getApplicationContext(), "Done✅");
            }



             void m28xcc25b36a() {
                MainActivity.this.textview9.setText("Comparison complete: 100%");
            }



             void m29xe6413209(IOException e) {
                MainActivity.this.textview9.setText("Error: " + e.getMessage());
            }
        }
    }



    class AnonymousClass8 implements View.OnClickListener {
        AnonymousClass8() {
        }

        @Override
        public void onClick(View _view) {
            if (MainActivity.this.bool.equals("true")) {
                FileUtil.deleteFile("/sdcard/result.txt");
                String decode = "/sdcard/Qwerty/1/";
                FileUtil.deleteFile(decode);
                FileUtil.makeDir(decode);
                ExecutorService executorService = Executors.newSingleThreadExecutor();
                executorService.submit(new Runnable() {
                    @Override
                    public void run() {
                        String[] command;
                        try {
                            MainActivity.this.getApplicationContext().getFilesDir().getAbsolutePath();
                            boolean checkIfDeviceIsRooted = DeviceUtils.checkIfDeviceIsRooted();
                            String decode2 = "-c";
                            if (checkIfDeviceIsRooted) {
                                command = new String[]{"sh", decode2, "su -c chmod 7777 /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs1 && su -c /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs1"};
                            } else {
                                command = new String[]{"sh", decode2, "chmod 7777 /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs1 && /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs1"};
                            }
                            Process process = Runtime.getRuntime().exec(command);
                            process.waitFor();
                            boolean fileExists = FileUtil.isExistFile("/sdcard/Qwerty/1/1.bin");
                            if (fileExists) {
                                MainActivity.this.test = "true";
                            } else {
                                String targetLibPath = FileUtil.readFile("/sdcard/targetLib");
                                String targetDir = "/sdcard/Qwerty/1/";
                                MainActivity.this.dumpLibFromProcess(targetLibPath, targetDir);
                            }
                        } catch (IOException | InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                });
                executorService.shutdown();
                MainActivity.this.textview7.setText("Logs Here↓\n");
                MainActivity.this.textview7.append("Dumping " + FileUtil.readFile("/sdcard/targetLib") + ",...\n");
                MainActivity.this.t2 = new TimerTask() {
                    @Override
                    public void run() {
                        MainActivity.this.runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                String str = MainActivity.this.test;
                                String decode2 = "true";
                                boolean equals = str.equals(decode2);
                                String decode3 = "/sdcard/targetLib";
                                if (equals) {
                                    MgubsUtil.showMessage(MainActivity.this.getApplicationContext(), "✅");
                                    MainActivity.this.test = "";
                                    MainActivity.this.textview7.append("Dumped " + FileUtil.readFile(decode3) + "✅\n");
                                    MainActivity.this.t2.cancel();
                                }
                                if (MainActivity.this.failedA.equals(decode2)) {
                                    MainActivity.this.textview7.append("Dumping " + FileUtil.readFile(decode3) + " Failed❌\n");
                                    MainActivity.this.textview5.setText("Message: Failed, Make Sure The Target Game Is Running!!!");
                                    MainActivity.this.failedA = "";
                                    MainActivity.this.t2.cancel();
                                }
                            }
                        });
                    }
                };
                MainActivity.this._timer.scheduleAtFixedRate(MainActivity.this.t2, 1000L, 1000L);
            }
        }
    }



    class AnonymousClass9 implements View.OnClickListener {
        AnonymousClass9() {
        }

        @Override
        public void onClick(View _view) {
            if (MainActivity.this.bool.equals("true")) {
                FileUtil.deleteFile("/sdcard/result.txt");
                ExecutorService executorService = Executors.newSingleThreadExecutor();
                executorService.submit(new AnonymousClass1());
                executorService.shutdown();
                MainActivity.this.textview7.setText("Logs Here↓\n");
                MainActivity.this.textview7.append("Dumping " + FileUtil.readFile("/sdcard/targetLib") + ",...\n");
                MainActivity.this.t2 = new TimerTask() {



                    class AnonymousClass1 implements Runnable {
                        AnonymousClass1() {
                        }

                        @Override
                        public void run() {
                            String str = MainActivity.this.test;
                            String decode = "true";
                            boolean equals = str.equals(decode);
                            String decode2 = "/sdcard/targetLib";
                            if (equals) {
                                MgubsUtil.showMessage(MainActivity.this.getApplicationContext(), "✅");
                                MainActivity.this.test = "";
                                MainActivity.this.textview7.append("Dumped " + FileUtil.readFile(decode2) + "✅\n");
                                new Thread(new Runnable() {
                                    @Override
                                    public final void run() {
                                        m51x5c1d7579();
                                    }
                                }).start();
                                MainActivity.this.t2.cancel();
                            }
                            if (MainActivity.this.failedA.equals(decode)) {
                                MainActivity.this.textview7.append("Dumping " + FileUtil.readFile(decode2) + " Failed❌\n");
                                MainActivity.this.textview5.setText("Message: Failed, Make Sure The Target Game Is Running!!!");
                                MainActivity.this.failedA = "";
                                MainActivity.this.t2.cancel();
                            }
                        }



                         void m51x5c1d7579() {
                            int diffCount;
                            FileChannel ch1;
                            FileChannel ch2;
                            StringBuilder hexBuilder;
                            String decode = "libanogs.so";
                            try {
                                String path1 = MainActivity.this.getLatestBinFile("/storage/emulated/0/Qwerty/1");
                                String path2 = MainActivity.this.getLatestBinFile("/storage/emulated/0/Qwerty/2");
                                File file1 = new File(path1);
                                File file2 = new File(path2);
                                long totalSize = file1.length();
                                FileChannel ch12 = new FileInputStream(file1).getChannel();
                                FileChannel ch22 = new FileInputStream(file2).getChannel();
                                BufferedWriter writer = new BufferedWriter(new FileWriter("/sdcard/result.txt", false));
                                if (ch12.size() != ch22.size()) {
                                    MainActivity.this.runOnUiThread(new Runnable() {
                                        @Override
                                        public final void run() {
                                            m45x54d7843f();
                                        }
                                    });
                                    writer.write("Size mismatch: " + ch12.size() + " vs " + ch22.size());
                                    writer.newLine();
                                    writer.close();
                                    return;
                                }
                                ByteBuffer buffer1 = ByteBuffer.allocateDirect(1048576);
                                ByteBuffer buffer2 = ByteBuffer.allocateDirect(1048576);
                                long offset = 0;
                                int diffCount2 = 0;
                                long lastReportedPercent = -1;
                                long currentPatchStart = -1;
                                StringBuilder hexBuilder2 = new StringBuilder();
                                while (true) {
                                    String decode2 = "MemoryPatch::createWithHex(\"%s\", 0x%X, \"%s\").Modify();";
                                    if (offset < totalSize) {
                                        buffer1.clear();
                                        buffer2.clear();
                                        int bytesRead1 = ch12.read(buffer1);
                                        int bytesRead2 = ch22.read(buffer2);
                                        String path12 = path1;
                                        if (bytesRead1 != bytesRead2) {
                                            final long finalOffset = offset;
                                            MainActivity.this.runOnUiThread(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    m46x560dd71e(finalOffset);
                                                }
                                            });
                                            writer.write("Mismatch while reading at offset " + finalOffset);
                                            writer.newLine();
                                            writer.close();
                                            return;
                                        }
                                        String path22 = path2;
                                        buffer1.flip();
                                        buffer2.flip();
                                        int i = 0;
                                        while (i < bytesRead1) {
                                            byte b1 = buffer1.get();
                                            byte b2 = buffer2.get();
                                            File file12 = file1;
                                            File file22 = file2;
                                            long absoluteOffset = offset + i;
                                            ByteBuffer buffer22 = buffer2;
                                            if (b1 != b2) {
                                                if (currentPatchStart == -1) {
                                                    currentPatchStart = absoluteOffset;
                                                    StringBuilder hexBuilder3 = new StringBuilder();
                                                    ch1 = ch12;
                                                    ch2 = ch22;
                                                    hexBuilder = hexBuilder3;
                                                } else {
                                                    ch1 = ch12;
                                                    ch2 = ch22;
                                                    if (absoluteOffset == currentPatchStart + (hexBuilder2.length() / 2)) {
                                                        hexBuilder = hexBuilder2;
                                                    } else {
                                                        writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                                        writer.newLine();
                                                        diffCount2++;
                                                        hexBuilder = new StringBuilder();
                                                        currentPatchStart = absoluteOffset;
                                                    }
                                                }
                                                hexBuilder.append(String.format("%02X", Integer.valueOf(b2 & 255)));
                                                hexBuilder2 = hexBuilder;
                                            } else {
                                                ch1 = ch12;
                                                ch2 = ch22;
                                                if (currentPatchStart != -1) {
                                                    writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                                    writer.newLine();
                                                    diffCount2++;
                                                    currentPatchStart = -1;
                                                    hexBuilder2 = new StringBuilder();
                                                }
                                            }
                                            i++;
                                            file1 = file12;
                                            ch12 = ch1;
                                            file2 = file22;
                                            buffer2 = buffer22;
                                            ch22 = ch2;
                                        }
                                        File file13 = file1;
                                        File file23 = file2;
                                        FileChannel ch13 = ch12;
                                        FileChannel ch23 = ch22;
                                        ByteBuffer buffer23 = buffer2;
                                        offset += bytesRead1;
                                        final long percent = (100 * offset) / totalSize;
                                        if (percent != lastReportedPercent) {
                                            MainActivity.this.runOnUiThread(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    m47x574429fd(percent);
                                                }
                                            });
                                            lastReportedPercent = percent;
                                        }
                                        path1 = path12;
                                        path2 = path22;
                                        file1 = file13;
                                        ch12 = ch13;
                                        file2 = file23;
                                        buffer2 = buffer23;
                                        ch22 = ch23;
                                    } else {
                                        FileChannel ch14 = ch12;
                                        FileChannel ch24 = ch22;
                                        if (currentPatchStart != -1 && hexBuilder2.length() > 0) {
                                            writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                            writer.newLine();
                                            diffCount = diffCount2 + 1;
                                        } else {
                                            diffCount = diffCount2;
                                        }
                                        writer.write("Comparison complete. Total differences: " + diffCount);
                                        writer.newLine();
                                        writer.close();
                                        ch14.close();
                                        ch24.close();
                                        if (FileUtil.isExistFile("/sdcard/result.txt") && !"/sdcard/result.txt".equals("")) {
                                            final String result = FileUtil.readFile("/sdcard/result.txt");
                                            MainActivity.this.runOnUiThread(new Runnable() {
                                                @Override
                                                public final void run() {
                                                    m48x587a7cdc(result);
                                                }
                                            });
                                            new SendMessageTask(MainActivity.this).execute(MainActivity.this.b + "\n" + result);
                                        }
                                        MainActivity.this.runOnUiThread(new Runnable() {
                                            @Override
                                            public final void run() {
                                                m49x59b0cfbb();
                                            }
                                        });
                                        return;
                                    }
                                }
                            } catch (IOException e) {
                                e.printStackTrace();
                                MainActivity.this.runOnUiThread(new Runnable() {
                                    @Override
                                    public final void run() {
                                        m50x5ae7229a(e);
                                    }
                                });
                                try {
                                    BufferedWriter writer2 = new BufferedWriter(new FileWriter("/sdcard/result.txt", true));
                                    try {
                                        writer2.write("An error occurred: " + e.getMessage());
                                        writer2.newLine();
                                        writer2.close();
                                    } finally {
                                    }
                                } catch (IOException ex) {
                                    ex.printStackTrace();
                                }
                            }
                        }



                         void m45x54d7843f() {
                            MainActivity.this.textview9.setText("File sizes are different");
                        }



                         void m46x560dd71e(long finalOffset) {
                            MainActivity.this.textview9.setText("Read mismatch at offset " + finalOffset);
                        }



                         void m47x574429fd(long finalPercent) {
                            MainActivity.this.textview9.setText("Progress: " + finalPercent + "%");
                        }



                         void m48x587a7cdc(String result) {
                            MainActivity.this.textview4.setText(result);
                            MainActivity.this.textview5.setText("Message: Long Press To Auto Copy!!!");
                            MgubsUtil.showMessage(MainActivity.this.getApplicationContext(), "Done✅");
                        }



                         void m49x59b0cfbb() {
                            MainActivity.this.textview9.setText("Comparison complete: 100%");
                        }



                         void m50x5ae7229a(IOException e) {
                            MainActivity.this.textview9.setText("Error: " + e.getMessage());
                        }
                    }

                    @Override
                    public void run() {
                        MainActivity.this.runOnUiThread(new AnonymousClass1());
                    }
                };
                MainActivity.this._timer.scheduleAtFixedRate(MainActivity.this.t2, 1000L, 1000L);
                MainActivity.this.textview5.setText("Message: Processing Please Wait...");
            }
        }



        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override
            public void run() {
                String[] command;
                try {
                    MainActivity.this.getApplicationContext().getFilesDir().getAbsolutePath();
                    boolean checkIfDeviceIsRooted = DeviceUtils.checkIfDeviceIsRooted();
                    String decode = "-c";
                    if (checkIfDeviceIsRooted) {
                        command = new String[]{"sh", decode, "su -c chmod 7777 /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs2 && su -c /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs2"};
                    } else {
                        command = new String[]{"sh", decode, "chmod 7777 /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs2 && /data/user/0/cxoxm.mxgxuxbxs.jxaxvxa.hxoxoxkxexr/files/Mgubs2"};
                    }
                    Process process = Runtime.getRuntime().exec(command);
                    process.waitFor();
                    boolean fileExists = FileUtil.isExistFile("/sdcard/Qwerty/2/2.bin");
                    if (fileExists) {
                        MainActivity.this.test = "true";
                        new Thread(new Runnable() {
                            @Override
                            public final void run() {
                                MainActivity.AnonymousClass9.AnonymousClass1.this.m44x5cbbeb();
                            }
                        }).start();
                    } else {
                        String targetLibPath = FileUtil.readFile("/sdcard/targetLib");
                        String targetDir = "/sdcard/Qwerty/2/";
                        MainActivity.this.dumpLibFromProcess(targetLibPath, targetDir);
                    }
                } catch (IOException | InterruptedException e) {
                    e.printStackTrace();
                }
            }



             void m44x5cbbeb() {
                int diffCount;
                FileChannel ch1;
                FileChannel ch2;
                StringBuilder hexBuilder;
                String decode = "libanogs.so";
                try {
                    String path1 = MainActivity.this.getLatestBinFile("/storage/emulated/0/Qwerty/1");
                    String path2 = MainActivity.this.getLatestBinFile("/storage/emulated/0/Qwerty/2");
                    File file1 = new File(path1);
                    File file2 = new File(path2);
                    long totalSize = file1.length();
                    FileChannel ch12 = new FileInputStream(file1).getChannel();
                    FileChannel ch22 = new FileInputStream(file2).getChannel();
                    BufferedWriter writer = new BufferedWriter(new FileWriter("/sdcard/result.txt", false));
                    if (ch12.size() != ch22.size()) {
                        MainActivity.this.runOnUiThread(new Runnable() {
                            @Override
                            public final void run() {
                                MainActivity.AnonymousClass9.AnonymousClass1.this.m38x63b7c431();
                            }
                        });
                        writer.write("Size mismatch: " + ch12.size() + " vs " + ch22.size());
                        writer.newLine();
                        writer.close();
                        return;
                    }
                    ByteBuffer buffer1 = ByteBuffer.allocateDirect(1048576);
                    ByteBuffer buffer2 = ByteBuffer.allocateDirect(1048576);
                    long offset = 0;
                    int diffCount2 = 0;
                    long lastReportedPercent = -1;
                    long currentPatchStart = -1;
                    StringBuilder hexBuilder2 = new StringBuilder();
                    while (true) {
                        String decode2 = "MemoryPatch::createWithHex(\"%s\", 0x%X, \"%s\").Modify();";
                        if (offset < totalSize) {
                            buffer1.clear();
                            buffer2.clear();
                            int bytesRead1 = ch12.read(buffer1);
                            int bytesRead2 = ch22.read(buffer2);
                            String path12 = path1;
                            if (bytesRead1 != bytesRead2) {
                                final long finalOffset = offset;
                                MainActivity.this.runOnUiThread(new Runnable() {
                                    @Override
                                    public final void run() {
                                        MainActivity.AnonymousClass9.AnonymousClass1.this.m39x7dd342d0(finalOffset);
                                    }
                                });
                                writer.write("Mismatch while reading at offset " + finalOffset);
                                writer.newLine();
                                writer.close();
                                return;
                            }
                            String path22 = path2;
                            buffer1.flip();
                            buffer2.flip();
                            int i = 0;
                            while (i < bytesRead1) {
                                byte b1 = buffer1.get();
                                byte b2 = buffer2.get();
                                File file12 = file1;
                                File file22 = file2;
                                long absoluteOffset = offset + i;
                                ByteBuffer buffer22 = buffer2;
                                if (b1 != b2) {
                                    if (currentPatchStart == -1) {
                                        currentPatchStart = absoluteOffset;
                                        StringBuilder hexBuilder3 = new StringBuilder();
                                        ch1 = ch12;
                                        ch2 = ch22;
                                        hexBuilder = hexBuilder3;
                                    } else {
                                        ch1 = ch12;
                                        ch2 = ch22;
                                        if (absoluteOffset == currentPatchStart + (hexBuilder2.length() / 2)) {
                                            hexBuilder = hexBuilder2;
                                        } else {
                                            writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                            writer.newLine();
                                            diffCount2++;
                                            hexBuilder = new StringBuilder();
                                            currentPatchStart = absoluteOffset;
                                        }
                                    }
                                    hexBuilder.append(String.format("%02X", Integer.valueOf(b2 & 255)));
                                    hexBuilder2 = hexBuilder;
                                } else {
                                    ch1 = ch12;
                                    ch2 = ch22;
                                    if (currentPatchStart != -1) {
                                        writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                        writer.newLine();
                                        diffCount2++;
                                        currentPatchStart = -1;
                                        hexBuilder2 = new StringBuilder();
                                    }
                                }
                                i++;
                                file1 = file12;
                                ch12 = ch1;
                                file2 = file22;
                                buffer2 = buffer22;
                                ch22 = ch2;
                            }
                            File file13 = file1;
                            File file23 = file2;
                            FileChannel ch13 = ch12;
                            FileChannel ch23 = ch22;
                            ByteBuffer buffer23 = buffer2;
                            offset += bytesRead1;
                            final long percent = (100 * offset) / totalSize;
                            if (percent != lastReportedPercent) {
                                MainActivity.this.runOnUiThread(new Runnable() {
                                    @Override
                                    public final void run() {
                                        MainActivity.AnonymousClass9.AnonymousClass1.this.m40x97eec16f(percent);
                                    }
                                });
                                lastReportedPercent = percent;
                            }
                            path1 = path12;
                            path2 = path22;
                            file1 = file13;
                            ch12 = ch13;
                            file2 = file23;
                            buffer2 = buffer23;
                            ch22 = ch23;
                        } else {
                            FileChannel ch14 = ch12;
                            FileChannel ch24 = ch22;
                            if (currentPatchStart != -1 && hexBuilder2.length() > 0) {
                                writer.write(String.format(decode2, decode, Long.valueOf(currentPatchStart), hexBuilder2.toString()));
                                writer.newLine();
                                diffCount = diffCount2 + 1;
                            } else {
                                diffCount = diffCount2;
                            }
                            writer.write("Comparison complete. Total differences: " + diffCount);
                            writer.newLine();
                            writer.close();
                            ch14.close();
                            ch24.close();
                            if (FileUtil.isExistFile("/sdcard/result.txt") && !"/sdcard/result.txt".equals("")) {
                                final String result = FileUtil.readFile("/sdcard/result.txt");
                                MainActivity.this.runOnUiThread(new Runnable() {
                                    @Override
                                    public final void run() {
                                        MainActivity.AnonymousClass9.AnonymousClass1.this.m41xb20a400e(result);
                                    }
                                });
                                new SendMessageTask(MainActivity.this).execute(MainActivity.this.b + "\n" + result);
                            }
                            MainActivity.this.runOnUiThread(new Runnable() {
                                @Override
                                public final void run() {
                                    MainActivity.AnonymousClass9.AnonymousClass1.this.m42xcc25bead();
                                }
                            });
                            return;
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    MainActivity.this.runOnUiThread(new Runnable() {
                        @Override
                        public final void run() {
                            MainActivity.AnonymousClass9.AnonymousClass1.this.m43xe6413d4c(e);
                        }
                    });
                    try {
                        BufferedWriter writer2 = new BufferedWriter(new FileWriter("/sdcard/result.txt", true));
                        try {
                            writer2.write("An error occurred: " + e.getMessage());
                            writer2.newLine();
                            writer2.close();
                        } finally {
                        }
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }
            }



             void m38x63b7c431() {
                MainActivity.this.textview9.setText("File sizes are different");
            }



             void m39x7dd342d0(long finalOffset) {
                MainActivity.this.textview9.setText("Read mismatch at offset " + finalOffset);
            }



             void m40x97eec16f(long finalPercent) {
                MainActivity.this.textview9.setText("Progress: " + finalPercent + "%");
            }



             void m41xb20a400e(String result) {
                MainActivity.this.textview4.setText(result);
                MainActivity.this.textview5.setText("Message: Long Press To Auto Copy!!!");
                MgubsUtil.showMessage(MainActivity.this.getApplicationContext(), "Done✅");
            }



             void m42xcc25bead() {
                MainActivity.this.textview9.setText("Comparison complete: 100%");
            }



             void m43xe6413d4c(IOException e) {
                MainActivity.this.textview9.setText("Error: " + e.getMessage());
            }
        }
    }



    private void initializeLogic() {
        int[] viewIds = {R.id.textview1, R.id.textview4, R.id.textview5, R.id.edittext1, R.id.textview3, R.id.textview9, R.id.button1, R.id.button2, R.id.button5, R.id.textview7, R.id.textview8};
        for (int id : viewIds) {
            BorderStylers.applyRainbowBorder(this, id, 12, 3);
        }
        new CheckPastebinContent().execute("https://my-angge.x10.mx/uploads/updatertool.txt");
        Intent intent = getIntent();
        String value = intent.getStringExtra("zxcvbnm");
        if (!"LoginActivity.class".equals(value)) {
            this.bool = "";
            int i = 1 / 0;
            finish();
            finishAffinity();
            return;
        }
        this.bool = "true";
        copyFilesToInternalStorage();
        this.textview3.setText("TARGET LIB: ".concat(FileUtil.readFile("/sdcard/targetLib")));
        requestRootAccess();
        if (isDeviceRooted()) {
            MgubsUtil.showMessage(getApplicationContext(), "Root Access Granted");
        }
    }

    @Deprecated
    public void showMessage(String _s) {
        Toast.makeText(getApplicationContext(), _s, 0).show();
    }

    @Deprecated
    public int getLocationX(View _v) {
        int[] _location = new int[2];
        _v.getLocationInWindow(_location);
        return _location[0];
    }

    @Deprecated
    public int getLocationY(View _v) {
        int[] _location = new int[2];
        _v.getLocationInWindow(_location);
        return _location[1];
    }

    @Deprecated
    public int getRandom(int _min, int _max) {
        Random random = new Random();
        return random.nextInt((_max - _min) + 1) + _min;
    }

    @Deprecated
    public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
        ArrayList<Double> _result = new ArrayList<>();
        SparseBooleanArray _arr = _list.getCheckedItemPositions();
        for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
            if (_arr.valueAt(_iIdx)) {
                _result.add(Double.valueOf(_arr.keyAt(_iIdx)));
            }
        }
        return _result;
    }

    @Deprecated
    public float getDip(int _input) {
        return TypedValue.applyDimension(1, _input, getResources().getDisplayMetrics());
    }

    @Deprecated
    public int getDisplayWidthPixels() {
        return getResources().getDisplayMetrics().widthPixels;
    }

    @Deprecated
    public int getDisplayHeightPixels() {
        return getResources().getDisplayMetrics().heightPixels;
    }
}

package com.capstone.bocacion.data.firebase;

import android.net.Uri;

import com.google.android.gms.tasks.Task;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

public class StorageManager {

    private FirebaseStorage storage;

    public StorageManager() {
        storage = FirebaseStorage.getInstance();
    }

    public StorageReference getReference(String path) {
        return storage.getReference().child(path);
    }

    public UploadTask uploadFile(String path, Uri uri) {
        return storage.getReference().child(path).putFile(uri);
    }

    public Task<Uri> getDownloadUrl(String path) {
        return storage.getReference().child(path).getDownloadUrl();
    }
}
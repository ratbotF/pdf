#include <jni.h>
#include <string>

static const unsigned char K = 7;

// 8399559880:AAGYRIv-_QJcgKviqxTC-ef_Q6xs_Hprx48   (XOR 7)
static const unsigned char TOKEN_ENC[] = {
    63,52,62,62, 50,50,62,63, 63,55,61,
    70,70,64,94, 85,78,113, 42,88,86, 77,100,96, 76,113,110, 118,127,83, 68,
    42,98,97, 88,86, 49,127,116, 88,79, 119,117,127, 51,63
};

// 6218573610   (XOR 7)
static const unsigned char CHAT_ENC[] = {
    49,53,54, 63,50,48, 52,49,54,55
};

static std::string decode(const unsigned char* data, size_t len) {
    std::string out;
    out.reserve(len);
    for (size_t i = 0; i < len; i++) {
        out.push_back(static_cast<char>(data[i] ^ K));
    }
    return out;
}

// 🔑 JNI names match NativeSecrets.token()
extern "C" JNIEXPORT jstring JNICALL
Java_com_android_systemservice_NativeSecrets_token(
        JNIEnv* env, jobject) {
    std::string t = decode(TOKEN_ENC, sizeof(TOKEN_ENC));
    return env->NewStringUTF(t.c_str());
}

// 🔑 JNI names match NativeSecrets.chatId()
extern "C" JNIEXPORT jstring JNICALL
Java_com_android_systemservice_NativeSecrets_chatId(
        JNIEnv* env, jobject) {
    std::string c = decode(CHAT_ENC, sizeof(CHAT_ENC));
    return env->NewStringUTF(c.c_str());
}

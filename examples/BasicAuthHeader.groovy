/*
 * Builds an Authorization header from a credential in the secure store.
 * On the tenant the alias is a deployed "User Credentials" artifact, locally
 * it comes from the Credentials tab or from "credentials" in config.json.
 */
import com.sap.it.script.v2.api.Message
import com.sap.it.api.ITApiFactory
import com.sap.it.api.securestore.SecureStoreService

def Message processData(Message message) {
    String alias = message.getProperty('credentialAlias')
    def secureStore = ITApiFactory.getService(SecureStoreService.class, null)
    def credential = secureStore.getUserCredential(alias)

    // getPassword() returns a char[], not a String
    String plain = credential.getUsername() + ':' + new String(credential.getPassword())
    message.setHeader('Authorization', 'Basic ' + plain.getBytes('UTF-8').encodeBase64().toString())
    return message
}

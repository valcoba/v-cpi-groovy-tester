/*
 * Looks up a mail recipient in a value mapping and falls back to a default.
 * Shows ValueMappingApi, which needs a deployed value mapping on the tenant.
 * Locally the values come from the CSV file named in the test case.
 */
import com.sap.it.script.v2.api.Message
import com.sap.it.api.ITApiFactory
import com.sap.it.api.mapping.ValueMappingApi

def Message processData(Message message) {
    String interfaceId = message.getProperty('interfaceId')
    def valueMapping = ITApiFactory.getApi(ValueMappingApi.class, null)
    String recipient = valueMapping.getMappedValue(
            'Alerting', 'InterfaceId', interfaceId, 'Alerting', 'Recipient')

    message.setProperty('defaultUsed', recipient == null)
    message.setBody("<Recipient>${recipient ?: 'default@example.com'}</Recipient>".toString())
    return message
}

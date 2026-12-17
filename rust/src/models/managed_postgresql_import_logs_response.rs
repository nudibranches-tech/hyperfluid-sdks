// this file is @generated
use super::managed_postgresql_import_container_logs::ManagedPostgresqlImportContainerLogs;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportLogsResponse {
    /// `fetch` first, then `restore`.
    pub containers: Vec<ManagedPostgresqlImportContainerLogs>,

    /// The import pod, absent while the Job has no pod or once it was reaped.
    pub pod_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportLogsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(containers: Vec<ManagedPostgresqlImportContainerLogs>) -> Self {
        Self {
            containers,
            pod_name: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlImportLogsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("containers")?;
        let field_1 = fields.optional("pod_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            containers: field_0,
            pod_name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlImportLogsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("containers", &self.containers)?;
        crate::models::codec::put_some(out, "pod_name", &self.pod_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlImportLogsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlImportLogsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

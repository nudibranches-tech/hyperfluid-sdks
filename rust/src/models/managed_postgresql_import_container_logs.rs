// this file is @generated

/// The log lines of one container of the import pod.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ManagedPostgresqlImportContainerLogs {
    /// `fetch` (download and pre-flight checks) or `restore` (psql / pg_restore).
    pub container: String,

    pub lines: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ManagedPostgresqlImportContainerLogs {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(container: impl Into<String>, lines: Vec<String>) -> Self {
        Self {
            container: container.into(),
            lines,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ManagedPostgresqlImportContainerLogs {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("container")?;
        let field_1 = fields.required("lines")?;
        let rest = fields.rest()?;
        Ok(Self {
            container: field_0,
            lines: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ManagedPostgresqlImportContainerLogs {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("container", &self.container)?;
        out.put("lines", &self.lines)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ManagedPostgresqlImportContainerLogs {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ManagedPostgresqlImportContainerLogs {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

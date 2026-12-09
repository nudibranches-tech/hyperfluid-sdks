// this file is @generated
use super::backup_state::BackupState;

/// A final backup as the Environments page shows it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct FinalBackupView {
    pub cluster_name: String,

    pub detail: Option<String>,

    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub key: String,

    pub state: BackupState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FinalBackupView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cluster_name: impl Into<String>,
        key: impl Into<String>,
        state: impl Into<BackupState>,
    ) -> Self {
        Self {
            cluster_name: cluster_name.into(),
            detail: None,
            finished_at: None,
            key: key.into(),
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for FinalBackupView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cluster_name")?;
        let field_1 = fields.optional("detail")?;
        let field_2 = fields.optional("finished_at")?;
        let field_3 = fields.required("key")?;
        let field_4 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            cluster_name: field_0,
            detail: field_1,
            finished_at: field_2,
            key: field_3,
            state: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FinalBackupView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cluster_name", &self.cluster_name)?;
        crate::models::codec::put_some(out, "detail", &self.detail)?;
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("key", &self.key)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FinalBackupView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FinalBackupView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

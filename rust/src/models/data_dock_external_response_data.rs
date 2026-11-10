// this file is @generated
use super::{
    data_dock_kind_external_response::DataDockKindExternalResponse,
    data_dock_status::DataDockStatus, effective_volume_backend::EffectiveVolumeBackend,
};

/// External API response — strips infra details (namespaces) from user-facing endpoints.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataDockExternalResponseData {
    pub connection_kind: DataDockKindExternalResponse,

    pub description: String,

    pub effective_volume_backend: Option<EffectiveVolumeBackend>,

    pub harbor_id: uuid::Uuid,

    pub host: String,

    pub id: uuid::Uuid,

    pub name: String,

    pub port: i32,

    pub refresh_interval: i32,

    pub refreshed_at: Option<chrono::DateTime<chrono::Utc>>,

    pub slug: String,

    pub status: DataDockStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDockExternalResponseData {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connection_kind: impl Into<DataDockKindExternalResponse>,
        description: impl Into<String>,
        harbor_id: uuid::Uuid,
        host: impl Into<String>,
        id: uuid::Uuid,
        name: impl Into<String>,
        port: i32,
        refresh_interval: i32,
        slug: impl Into<String>,
        status: impl Into<DataDockStatus>,
    ) -> Self {
        Self {
            connection_kind: connection_kind.into(),
            description: description.into(),
            effective_volume_backend: None,
            harbor_id,
            host: host.into(),
            id,
            name: name.into(),
            port,
            refresh_interval,
            refreshed_at: None,
            slug: slug.into(),
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataDockExternalResponseData {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connection_kind")?;
        let field_1 = fields.required("description")?;
        let field_2 = fields.optional("effective_volume_backend")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("host")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("port")?;
        let field_8 = fields.required("refresh_interval")?;
        let field_9 = fields.optional("refreshed_at")?;
        let field_10 = fields.required("slug")?;
        let field_11 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            connection_kind: field_0,
            description: field_1,
            effective_volume_backend: field_2,
            harbor_id: field_3,
            host: field_4,
            id: field_5,
            name: field_6,
            port: field_7,
            refresh_interval: field_8,
            refreshed_at: field_9,
            slug: field_10,
            status: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDockExternalResponseData {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("connection_kind", &self.connection_kind)?;
        out.put("description", &self.description)?;
        crate::models::codec::put_some(
            out,
            "effective_volume_backend",
            &self.effective_volume_backend,
        )?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("host", &self.host)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("port", &self.port)?;
        out.put("refresh_interval", &self.refresh_interval)?;
        crate::models::codec::put_some(out, "refreshed_at", &self.refreshed_at)?;
        out.put("slug", &self.slug)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataDockExternalResponseData {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataDockExternalResponseData {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

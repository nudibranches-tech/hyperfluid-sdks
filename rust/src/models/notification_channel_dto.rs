// this file is @generated
use super::{channel_kind::ChannelKind, matrix_channel_dto::MatrixChannelDto};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NotificationChannelDto {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub enabled: bool,

    pub id: uuid::Uuid,

    pub kind: ChannelKind,

    pub matrix: Option<MatrixChannelDto>,

    pub name: String,

    /// Email channels only. Empty means "the organization's admins".
    pub recipients: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Webhook channels only, and deliberately truncated — the full URL is a
    /// credential.
    pub url_masked: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NotificationChannelDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        enabled: bool,
        id: uuid::Uuid,
        kind: impl Into<ChannelKind>,
        name: impl Into<String>,
        recipients: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            enabled,
            id,
            kind: kind.into(),
            matrix: None,
            name: name.into(),
            recipients,
            updated_at,
            url_masked: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NotificationChannelDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("enabled")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.optional("matrix")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.required("recipients")?;
        let field_7 = fields.required("updated_at")?;
        let field_8 = fields.optional("url_masked")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            enabled: field_1,
            id: field_2,
            kind: field_3,
            matrix: field_4,
            name: field_5,
            recipients: field_6,
            updated_at: field_7,
            url_masked: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NotificationChannelDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("enabled", &self.enabled)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "matrix", &self.matrix)?;
        out.put("name", &self.name)?;
        out.put("recipients", &self.recipients)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "url_masked", &self.url_masked)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NotificationChannelDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NotificationChannelDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

// this file is @generated
use super::{channel_kind::ChannelKind, matrix_channel_body::MatrixChannelBody};

#[derive(Clone, Debug, PartialEq)]
pub struct ChannelBody {
    pub enabled: Option<bool>,

    pub kind: ChannelKind,

    pub matrix: Option<Option<MatrixChannelBody>>,

    pub name: String,

    pub recipients: Option<Vec<String>>,

    /// Webhook kinds only, rejected for email. Required on create; on update,
    /// omitting it keeps the stored URL — reads never return it in full, so a
    /// caller cannot echo it back.
    pub url: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChannelBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<ChannelKind>, name: impl Into<String>) -> Self {
        Self {
            enabled: None,
            kind: kind.into(),
            matrix: None,
            name: name.into(),
            recipients: None,
            url: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `enabled`.
    #[must_use]
    pub fn enabled(mut self, enabled: impl Into<bool>) -> Self {
        self.enabled = Some(enabled.into());
        self
    }

    /// Sets `matrix`.
    #[must_use]
    pub fn matrix(mut self, matrix: impl Into<MatrixChannelBody>) -> Self {
        self.matrix = Some(Some(matrix.into()));
        self
    }

    /// Sends `matrix` as `null`, clearing it.
    #[must_use]
    pub fn clear_matrix(mut self) -> Self {
        self.matrix = Some(None);
        self
    }

    /// Sets `recipients`.
    #[must_use]
    pub fn recipients(mut self, recipients: impl Into<Vec<String>>) -> Self {
        self.recipients = Some(recipients.into());
        self
    }

    /// Sets `url`.
    #[must_use]
    pub fn url(mut self, url: impl Into<String>) -> Self {
        self.url = Some(Some(url.into()));
        self
    }

    /// Sends `url` as `null`, clearing it.
    #[must_use]
    pub fn clear_url(mut self) -> Self {
        self.url = Some(None);
        self
    }
}

impl crate::models::codec::Decode for ChannelBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("enabled")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.nullable("matrix")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.optional("recipients")?;
        let field_5 = fields.nullable("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            enabled: field_0,
            kind: field_1,
            matrix: field_2,
            name: field_3,
            recipients: field_4,
            url: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChannelBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "enabled", &self.enabled)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "matrix", &self.matrix)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "recipients", &self.recipients)?;
        crate::models::codec::put_some(out, "url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChannelBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChannelBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

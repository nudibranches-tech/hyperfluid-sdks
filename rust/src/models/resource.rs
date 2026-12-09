// this file is @generated
use super::{previews_choice::PreviewsChoice, ygg_resource_kind::YggResourceKind};

/// A piece of infrastructure a part needs, in the platform's own kinds.
#[derive(Clone, Debug, PartialEq)]
pub struct Resource {
    pub config: Option<std::collections::HashMap<String, serde_json::Value>>,

    /// The organization's existing resource (name or id) this one attaches instead of having one
    /// made: never deleted by Yggdrasil, only detached (`postgres`, `bucket`).
    pub existing: Option<String>,

    pub id: String,

    pub kind: YggResourceKind,

    pub name: String,

    /// The slug of the part that owns it.
    pub part: String,

    pub previews: Option<PreviewsChoice>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Resource {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        kind: impl Into<YggResourceKind>,
        name: impl Into<String>,
        part: impl Into<String>,
    ) -> Self {
        Self {
            config: None,
            existing: None,
            id: id.into(),
            kind: kind.into(),
            name: name.into(),
            part: part.into(),
            previews: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `config`.
    #[must_use]
    pub fn config(
        mut self,
        config: impl Into<std::collections::HashMap<String, serde_json::Value>>,
    ) -> Self {
        self.config = Some(config.into());
        self
    }

    /// Sets `existing`.
    #[must_use]
    pub fn existing(mut self, existing: impl Into<String>) -> Self {
        self.existing = Some(existing.into());
        self
    }

    /// Sets `previews`.
    #[must_use]
    pub fn previews(mut self, previews: impl Into<PreviewsChoice>) -> Self {
        self.previews = Some(previews.into());
        self
    }
}

impl crate::models::codec::Decode for Resource {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("config")?;
        let field_1 = fields.optional("existing")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("part")?;
        let field_6 = fields.optional("previews")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            existing: field_1,
            id: field_2,
            kind: field_3,
            name: field_4,
            part: field_5,
            previews: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Resource {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "config", &self.config)?;
        crate::models::codec::put_some(out, "existing", &self.existing)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        out.put("part", &self.part)?;
        crate::models::codec::put_some(out, "previews", &self.previews)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Resource {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Resource {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

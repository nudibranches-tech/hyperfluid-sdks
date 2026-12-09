// this file is @generated
use super::{
    part_kind::PartKind, template_bucket::TemplateBucket, template_database::TemplateDatabase,
    template_volume::TemplateVolume,
};

/// One deployable part of a template, with what runs it and what it keeps.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TemplatePart {
    pub bucket: Option<TemplateBucket>,

    pub database: Option<TemplateDatabase>,

    /// The path the platform probes.
    pub health: String,

    pub kind: PartKind,

    pub name: String,

    pub port: i32,

    /// "Python 3.12".
    pub runtime: String,

    pub volume: Option<TemplateVolume>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TemplatePart {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        health: impl Into<String>,
        kind: impl Into<PartKind>,
        name: impl Into<String>,
        port: i32,
        runtime: impl Into<String>,
    ) -> Self {
        Self {
            bucket: None,
            database: None,
            health: health.into(),
            kind: kind.into(),
            name: name.into(),
            port,
            runtime: runtime.into(),
            volume: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TemplatePart {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bucket")?;
        let field_1 = fields.optional("database")?;
        let field_2 = fields.required("health")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("port")?;
        let field_6 = fields.required("runtime")?;
        let field_7 = fields.optional("volume")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket: field_0,
            database: field_1,
            health: field_2,
            kind: field_3,
            name: field_4,
            port: field_5,
            runtime: field_6,
            volume: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TemplatePart {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bucket", &self.bucket)?;
        crate::models::codec::put_some(out, "database", &self.database)?;
        out.put("health", &self.health)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        out.put("port", &self.port)?;
        out.put("runtime", &self.runtime)?;
        crate::models::codec::put_some(out, "volume", &self.volume)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TemplatePart {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TemplatePart {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

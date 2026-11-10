// this file is @generated
use super::{atlas_article_summary::AtlasArticleSummary, atlas_persona::AtlasPersona};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AtlasManifest {
    pub articles: Vec<AtlasArticleSummary>,

    pub personas: Vec<AtlasPersona>,

    pub schema_version: i32,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AtlasManifest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        articles: Vec<AtlasArticleSummary>,
        personas: Vec<AtlasPersona>,
        schema_version: i32,
        version: impl Into<String>,
    ) -> Self {
        Self {
            articles,
            personas,
            schema_version,
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AtlasManifest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("articles")?;
        let field_1 = fields.required("personas")?;
        let field_2 = fields.required("schema_version")?;
        let field_3 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            articles: field_0,
            personas: field_1,
            schema_version: field_2,
            version: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AtlasManifest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("articles", &self.articles)?;
        out.put("personas", &self.personas)?;
        out.put("schema_version", &self.schema_version)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AtlasManifest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AtlasManifest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

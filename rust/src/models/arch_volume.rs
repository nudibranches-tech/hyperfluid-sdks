// this file is @generated
use super::fact_origin::FactOrigin;

/// A disk attached to a part.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArchVolume {
    /// Whether anything backs it up. Nothing does today: "Backups: none".
    pub backed_up: bool,

    pub declared_in: FactOrigin,

    pub mount_path: String,

    pub name: String,

    pub part: String,

    pub size: Option<String>,

    pub size_from: Option<FactOrigin>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchVolume {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        backed_up: bool,
        declared_in: FactOrigin,
        mount_path: impl Into<String>,
        name: impl Into<String>,
        part: impl Into<String>,
    ) -> Self {
        Self {
            backed_up,
            declared_in,
            mount_path: mount_path.into(),
            name: name.into(),
            part: part.into(),
            size: None,
            size_from: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArchVolume {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("backed_up")?;
        let field_1 = fields.required("declared_in")?;
        let field_2 = fields.required("mount_path")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("part")?;
        let field_5 = fields.optional("size")?;
        let field_6 = fields.optional("size_from")?;
        let rest = fields.rest()?;
        Ok(Self {
            backed_up: field_0,
            declared_in: field_1,
            mount_path: field_2,
            name: field_3,
            part: field_4,
            size: field_5,
            size_from: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchVolume {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("backed_up", &self.backed_up)?;
        out.put("declared_in", &self.declared_in)?;
        out.put("mount_path", &self.mount_path)?;
        out.put("name", &self.name)?;
        out.put("part", &self.part)?;
        crate::models::codec::put_some(out, "size", &self.size)?;
        crate::models::codec::put_some(out, "size_from", &self.size_from)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchVolume {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchVolume {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

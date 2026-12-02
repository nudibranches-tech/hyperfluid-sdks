// this file is @generated
use super::helm_conversion_object_ref::HelmConversionObjectRef;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionLedgerSecret {
    pub keys: Vec<String>,

    pub name: String,

    pub used_by: Vec<HelmConversionObjectRef>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionLedgerSecret {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        keys: Vec<String>,
        name: impl Into<String>,
        used_by: Vec<HelmConversionObjectRef>,
    ) -> Self {
        Self {
            keys,
            name: name.into(),
            used_by,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionLedgerSecret {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("keys")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("used_by")?;
        let rest = fields.rest()?;
        Ok(Self {
            keys: field_0,
            name: field_1,
            used_by: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionLedgerSecret {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("keys", &self.keys)?;
        out.put("name", &self.name)?;
        out.put("used_by", &self.used_by)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionLedgerSecret {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionLedgerSecret {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

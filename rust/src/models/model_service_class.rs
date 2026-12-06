// this file is @generated
use super::{class_source::ClassSource, model_owner::ModelOwner};

/// The service class the organization gets on one model (D8).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ModelServiceClass {
    /// The model's policy has a `priority` block, so classes are in force on
    /// it. False: the gateway applies no class and serves in arrival order.
    pub class_applies: bool,

    pub model: String,

    pub owner: ModelOwner,

    /// Reserved slots listed for the organization on this model, cluster-wide.
    pub reserved_slots: Option<i32>,

    pub service_class: String,

    pub source: ClassSource,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelServiceClass {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        class_applies: bool,
        model: impl Into<String>,
        owner: impl Into<ModelOwner>,
        service_class: impl Into<String>,
        source: impl Into<ClassSource>,
    ) -> Self {
        Self {
            class_applies,
            model: model.into(),
            owner: owner.into(),
            reserved_slots: None,
            service_class: service_class.into(),
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelServiceClass {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("class_applies")?;
        let field_1 = fields.required("model")?;
        let field_2 = fields.required("owner")?;
        let field_3 = fields.optional("reserved_slots")?;
        let field_4 = fields.required("service_class")?;
        let field_5 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            class_applies: field_0,
            model: field_1,
            owner: field_2,
            reserved_slots: field_3,
            service_class: field_4,
            source: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelServiceClass {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("class_applies", &self.class_applies)?;
        out.put("model", &self.model)?;
        out.put("owner", &self.owner)?;
        crate::models::codec::put_some(out, "reserved_slots", &self.reserved_slots)?;
        out.put("service_class", &self.service_class)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelServiceClass {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelServiceClass {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

// this file is @generated
use super::user_pool_spec::UserPoolSpec;

#[derive(Clone, Debug, PartialEq)]
pub struct CreateUserPoolRequest {
    /// Kubernetes name of the pool: lowercase letters, digits and dashes, at most 40.
    pub name: String,

    pub spec: UserPoolSpec,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateUserPoolRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, spec: UserPoolSpec) -> Self {
        Self {
            name: name.into(),
            spec,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateUserPoolRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.required("spec")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            spec: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateUserPoolRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        out.put("spec", &self.spec)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateUserPoolRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateUserPoolRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

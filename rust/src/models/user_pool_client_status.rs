// this file is @generated
use super::user_pool_phase::UserPoolPhase;

#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct UserPoolClientStatus {
    pub client_id: Option<String>,

    pub conditions: Option<Vec<std::collections::HashMap<String, serde_json::Value>>>,

    pub observed_generation: Option<i64>,

    pub phase: Option<UserPoolPhase>,

    /// Facade id of the pool `client_id` is registered in. A client whose
    /// `poolRef` moved is unregistered from this pool first.
    pub pool_id: Option<String>,

    /// Secret in the same namespace holding `client_id`, `client_secret` and
    /// `issuer` (Confidential and Machine only).
    pub secret_name: Option<String>,

    /// The `ROTATE_SECRET_ANNOTATION` value the current secret answers.
    pub secret_rotation: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserPoolClientStatus {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            client_id: None,
            conditions: None,
            observed_generation: None,
            phase: None,
            pool_id: None,
            secret_name: None,
            secret_rotation: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UserPoolClientStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("clientId")?;
        let field_1 = fields.optional("conditions")?;
        let field_2 = fields.optional("observedGeneration")?;
        let field_3 = fields.optional("phase")?;
        let field_4 = fields.optional("poolId")?;
        let field_5 = fields.optional("secretName")?;
        let field_6 = fields.optional("secretRotation")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_id: field_0,
            conditions: field_1,
            observed_generation: field_2,
            phase: field_3,
            pool_id: field_4,
            secret_name: field_5,
            secret_rotation: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserPoolClientStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "clientId", &self.client_id)?;
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        crate::models::codec::put_some(out, "observedGeneration", &self.observed_generation)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "poolId", &self.pool_id)?;
        crate::models::codec::put_some(out, "secretName", &self.secret_name)?;
        crate::models::codec::put_some(out, "secretRotation", &self.secret_rotation)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserPoolClientStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserPoolClientStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

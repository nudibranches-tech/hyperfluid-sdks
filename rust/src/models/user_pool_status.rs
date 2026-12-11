// this file is @generated
use super::user_pool_phase::UserPoolPhase;

#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct UserPoolStatus {
    pub conditions: Option<Vec<std::collections::HashMap<String, serde_json::Value>>>,

    /// The host the pool is served on, allocated once and never recomputed.
    pub host: Option<String>,

    pub issuer: Option<String>,

    pub observed_generation: Option<i64>,

    pub phase: Option<UserPoolPhase>,

    /// The facade's id for the pool, stable for its whole life.
    pub pool_id: Option<String>,

    /// Codes of the security rules the operator applied to the spec
    /// (`Restriction::code`), for the console to explain.
    pub restrictions: Option<Vec<String>>,

    /// The pool's client in the organization's realm, deleted once the staff
    /// connection leaves the spec.
    pub staff_client: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserPoolStatus {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            conditions: None,
            host: None,
            issuer: None,
            observed_generation: None,
            phase: None,
            pool_id: None,
            restrictions: None,
            staff_client: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UserPoolStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("conditions")?;
        let field_1 = fields.optional("host")?;
        let field_2 = fields.optional("issuer")?;
        let field_3 = fields.optional("observedGeneration")?;
        let field_4 = fields.optional("phase")?;
        let field_5 = fields.optional("poolId")?;
        let field_6 = fields.optional("restrictions")?;
        let field_7 = fields.optional("staffClient")?;
        let rest = fields.rest()?;
        Ok(Self {
            conditions: field_0,
            host: field_1,
            issuer: field_2,
            observed_generation: field_3,
            phase: field_4,
            pool_id: field_5,
            restrictions: field_6,
            staff_client: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserPoolStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        crate::models::codec::put_some(out, "host", &self.host)?;
        crate::models::codec::put_some(out, "issuer", &self.issuer)?;
        crate::models::codec::put_some(out, "observedGeneration", &self.observed_generation)?;
        crate::models::codec::put_some(out, "phase", &self.phase)?;
        crate::models::codec::put_some(out, "poolId", &self.pool_id)?;
        crate::models::codec::put_some(out, "restrictions", &self.restrictions)?;
        crate::models::codec::put_some(out, "staffClient", &self.staff_client)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserPoolStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserPoolStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

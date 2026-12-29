// this file is @generated

/// The limits that apply, every field set.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpEffectiveLimits {
    pub argument_bytes: i64,

    pub call_duration_seconds: i32,

    pub in_flight_per_key: i32,

    pub in_flight_per_organization: i32,

    /// Calls at once on this server for one organization.
    pub in_flight_per_server: i32,

    pub result_bytes: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpEffectiveLimits {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        argument_bytes: i64,
        call_duration_seconds: i32,
        in_flight_per_key: i32,
        in_flight_per_organization: i32,
        in_flight_per_server: i32,
        result_bytes: i64,
    ) -> Self {
        Self {
            argument_bytes,
            call_duration_seconds,
            in_flight_per_key,
            in_flight_per_organization,
            in_flight_per_server,
            result_bytes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpEffectiveLimits {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("argument_bytes")?;
        let field_1 = fields.required("call_duration_seconds")?;
        let field_2 = fields.required("in_flight_per_key")?;
        let field_3 = fields.required("in_flight_per_organization")?;
        let field_4 = fields.required("in_flight_per_server")?;
        let field_5 = fields.required("result_bytes")?;
        let rest = fields.rest()?;
        Ok(Self {
            argument_bytes: field_0,
            call_duration_seconds: field_1,
            in_flight_per_key: field_2,
            in_flight_per_organization: field_3,
            in_flight_per_server: field_4,
            result_bytes: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpEffectiveLimits {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("argument_bytes", &self.argument_bytes)?;
        out.put("call_duration_seconds", &self.call_duration_seconds)?;
        out.put("in_flight_per_key", &self.in_flight_per_key)?;
        out.put(
            "in_flight_per_organization",
            &self.in_flight_per_organization,
        )?;
        out.put("in_flight_per_server", &self.in_flight_per_server)?;
        out.put("result_bytes", &self.result_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpEffectiveLimits {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpEffectiveLimits {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

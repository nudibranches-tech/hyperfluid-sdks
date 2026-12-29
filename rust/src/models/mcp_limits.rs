// this file is @generated

/// Limits an entry or a server declares. An absent field is inherited.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct McpLimits {
    pub argument_bytes: Option<i64>,

    pub call_duration_seconds: Option<i32>,

    pub in_flight_per_key: Option<i32>,

    pub in_flight_per_organization: Option<i32>,

    /// Calls in flight on this server for one organization.
    pub in_flight_per_server: Option<i32>,

    pub result_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpLimits {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            argument_bytes: None,
            call_duration_seconds: None,
            in_flight_per_key: None,
            in_flight_per_organization: None,
            in_flight_per_server: None,
            result_bytes: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `argument_bytes`.
    #[must_use]
    pub fn argument_bytes(mut self, argument_bytes: impl Into<i64>) -> Self {
        self.argument_bytes = Some(argument_bytes.into());
        self
    }

    /// Sets `call_duration_seconds`.
    #[must_use]
    pub fn call_duration_seconds(mut self, call_duration_seconds: impl Into<i32>) -> Self {
        self.call_duration_seconds = Some(call_duration_seconds.into());
        self
    }

    /// Sets `in_flight_per_key`.
    #[must_use]
    pub fn in_flight_per_key(mut self, in_flight_per_key: impl Into<i32>) -> Self {
        self.in_flight_per_key = Some(in_flight_per_key.into());
        self
    }

    /// Sets `in_flight_per_organization`.
    #[must_use]
    pub fn in_flight_per_organization(
        mut self,
        in_flight_per_organization: impl Into<i32>,
    ) -> Self {
        self.in_flight_per_organization = Some(in_flight_per_organization.into());
        self
    }

    /// Sets `in_flight_per_server`.
    #[must_use]
    pub fn in_flight_per_server(mut self, in_flight_per_server: impl Into<i32>) -> Self {
        self.in_flight_per_server = Some(in_flight_per_server.into());
        self
    }

    /// Sets `result_bytes`.
    #[must_use]
    pub fn result_bytes(mut self, result_bytes: impl Into<i64>) -> Self {
        self.result_bytes = Some(result_bytes.into());
        self
    }
}

impl crate::models::codec::Decode for McpLimits {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("argumentBytes")?;
        let field_1 = fields.optional("callDurationSeconds")?;
        let field_2 = fields.optional("inFlightPerKey")?;
        let field_3 = fields.optional("inFlightPerOrganization")?;
        let field_4 = fields.optional("inFlightPerServer")?;
        let field_5 = fields.optional("resultBytes")?;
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

impl crate::models::codec::Encode for McpLimits {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "argumentBytes", &self.argument_bytes)?;
        crate::models::codec::put_some(out, "callDurationSeconds", &self.call_duration_seconds)?;
        crate::models::codec::put_some(out, "inFlightPerKey", &self.in_flight_per_key)?;
        crate::models::codec::put_some(
            out,
            "inFlightPerOrganization",
            &self.in_flight_per_organization,
        )?;
        crate::models::codec::put_some(out, "inFlightPerServer", &self.in_flight_per_server)?;
        crate::models::codec::put_some(out, "resultBytes", &self.result_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpLimits {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpLimits {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

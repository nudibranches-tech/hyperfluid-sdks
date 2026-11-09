// this file is @generated

/// Wire shape of `DevWorkstation.spec.network`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DevWorkstationNetworkResponse {
    pub allowlists: Vec<String>,

    pub egress_profile: String,

    pub extra_fqdns: Vec<String>,

    pub llm_providers: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationNetworkResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allowlists: Vec<String>,
        egress_profile: impl Into<String>,
        extra_fqdns: Vec<String>,
        llm_providers: Vec<String>,
    ) -> Self {
        Self {
            allowlists,
            egress_profile: egress_profile.into(),
            extra_fqdns,
            llm_providers,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DevWorkstationNetworkResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allowlists")?;
        let field_1 = fields.required("egress_profile")?;
        let field_2 = fields.required("extra_fqdns")?;
        let field_3 = fields.required("llm_providers")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowlists: field_0,
            egress_profile: field_1,
            extra_fqdns: field_2,
            llm_providers: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DevWorkstationNetworkResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allowlists", &self.allowlists)?;
        out.put("egress_profile", &self.egress_profile)?;
        out.put("extra_fqdns", &self.extra_fqdns)?;
        out.put("llm_providers", &self.llm_providers)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DevWorkstationNetworkResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DevWorkstationNetworkResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

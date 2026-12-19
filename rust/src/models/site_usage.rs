// this file is @generated

/// Tokens and requests served by one site for one reason, in a window.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SiteUsage {
    pub input_tokens: i64,

    pub output_tokens: i64,

    pub request_count: i64,

    /// `home`, `overflow_saturated`, `overflow_unhealthy`, `constraint` or
    /// `fallback`. Absent like `site`.
    pub route_reason: Option<String>,

    /// The site's public alias. Absent: usage the gateway did not attribute to
    /// a site (federation off, or before it was turned on).
    pub site: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SiteUsage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(input_tokens: i64, output_tokens: i64, request_count: i64) -> Self {
        Self {
            input_tokens,
            output_tokens,
            request_count,
            route_reason: None,
            site: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SiteUsage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("input_tokens")?;
        let field_1 = fields.required("output_tokens")?;
        let field_2 = fields.required("request_count")?;
        let field_3 = fields.optional("route_reason")?;
        let field_4 = fields.optional("site")?;
        let rest = fields.rest()?;
        Ok(Self {
            input_tokens: field_0,
            output_tokens: field_1,
            request_count: field_2,
            route_reason: field_3,
            site: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SiteUsage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("input_tokens", &self.input_tokens)?;
        out.put("output_tokens", &self.output_tokens)?;
        out.put("request_count", &self.request_count)?;
        crate::models::codec::put_some(out, "route_reason", &self.route_reason)?;
        crate::models::codec::put_some(out, "site", &self.site)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SiteUsage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SiteUsage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

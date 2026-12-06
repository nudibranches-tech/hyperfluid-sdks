// this file is @generated
use super::role_holders::RoleHolders;

/// What an edit of a role's permission bundle would do (ADR-0077 cycle 2,
/// D-C2-15).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RoleChangePreview {
    /// The role holds no sensitive permission today and would after the edit.
    pub becomes_sensitive: bool,

    pub holders: RoleHolders,

    /// Holders that keep a removed permission through another allow.
    pub lose_elsewhere_held: i32,

    /// Saving the added permissions directly is refused
    /// (`DIRECT_CHANGE_NEEDS_REQUEST`): send a `role_change` request instead.
    pub needs_request: bool,

    /// Open requests for the role that would then need the sensitive rule.
    pub open_requests_reclassified: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RoleChangePreview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        becomes_sensitive: bool,
        holders: RoleHolders,
        lose_elsewhere_held: i32,
        needs_request: bool,
        open_requests_reclassified: i32,
    ) -> Self {
        Self {
            becomes_sensitive,
            holders,
            lose_elsewhere_held,
            needs_request,
            open_requests_reclassified,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RoleChangePreview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("becomes_sensitive")?;
        let field_1 = fields.required("holders")?;
        let field_2 = fields.required("lose_elsewhere_held")?;
        let field_3 = fields.required("needs_request")?;
        let field_4 = fields.required("open_requests_reclassified")?;
        let rest = fields.rest()?;
        Ok(Self {
            becomes_sensitive: field_0,
            holders: field_1,
            lose_elsewhere_held: field_2,
            needs_request: field_3,
            open_requests_reclassified: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RoleChangePreview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("becomes_sensitive", &self.becomes_sensitive)?;
        out.put("holders", &self.holders)?;
        out.put("lose_elsewhere_held", &self.lose_elsewhere_held)?;
        out.put("needs_request", &self.needs_request)?;
        out.put(
            "open_requests_reclassified",
            &self.open_requests_reclassified,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RoleChangePreview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RoleChangePreview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

// this file is @generated

/// How many lines answer each question, over the lines the environment and
/// principal filters keep, whatever the filter of the page.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct InventoryCounts {
    pub changed_without_request: i32,

    pub direct_outside_groups: i32,

    pub ending_in_7_days: i32,

    pub roles_changed_since_request: i32,

    pub sensitive_holders: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl InventoryCounts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        changed_without_request: i32,
        direct_outside_groups: i32,
        ending_in_7_days: i32,
        roles_changed_since_request: i32,
        sensitive_holders: i32,
    ) -> Self {
        Self {
            changed_without_request,
            direct_outside_groups,
            ending_in_7_days,
            roles_changed_since_request,
            sensitive_holders,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for InventoryCounts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("changed_without_request")?;
        let field_1 = fields.required("direct_outside_groups")?;
        let field_2 = fields.required("ending_in_7_days")?;
        let field_3 = fields.required("roles_changed_since_request")?;
        let field_4 = fields.required("sensitive_holders")?;
        let rest = fields.rest()?;
        Ok(Self {
            changed_without_request: field_0,
            direct_outside_groups: field_1,
            ending_in_7_days: field_2,
            roles_changed_since_request: field_3,
            sensitive_holders: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for InventoryCounts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("changed_without_request", &self.changed_without_request)?;
        out.put("direct_outside_groups", &self.direct_outside_groups)?;
        out.put("ending_in_7_days", &self.ending_in_7_days)?;
        out.put(
            "roles_changed_since_request",
            &self.roles_changed_since_request,
        )?;
        out.put("sensitive_holders", &self.sensitive_holders)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for InventoryCounts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for InventoryCounts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

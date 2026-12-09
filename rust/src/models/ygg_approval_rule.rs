// this file is @generated
use super::{approver::Approver, ygg_rule_condition::YggRuleCondition};

/// A rule of a catalog, as stored. Named `YggApprovalRule` in the API: the access requests' own
/// `ApprovalRule` is another schema of the console.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct YggApprovalRule {
    pub approver: Approver,

    /// The oldest version of the rule with its current condition and approver: an approval given
    /// under any version from it on still counts (switching a rule off and on voids nothing).
    pub basis_version: i32,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: Option<uuid::Uuid>,

    pub enabled: bool,

    pub id: uuid::Uuid,

    /// One sentence the requester and the approver read ("Apps reachable from outside are checked
    /// by IT").
    pub reason: String,

    /// Seeded by the platform with the catalog's defaults, not written by a person.
    pub seeded: bool,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub updated_by: Option<uuid::Uuid>,

    /// Starts at 1, one more on every save that changes when it fires, who approves or whether it
    /// is on (a new reason moves no version): an approval records the version of the rule that
    /// asked for it.
    pub version: i32,

    pub when: YggRuleCondition,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl YggApprovalRule {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approver: impl Into<Approver>,
        basis_version: i32,
        created_at: chrono::DateTime<chrono::Utc>,
        enabled: bool,
        id: uuid::Uuid,
        reason: impl Into<String>,
        seeded: bool,
        updated_at: chrono::DateTime<chrono::Utc>,
        version: i32,
        when: impl Into<YggRuleCondition>,
    ) -> Self {
        Self {
            approver: approver.into(),
            basis_version,
            created_at,
            created_by: None,
            enabled,
            id,
            reason: reason.into(),
            seeded,
            updated_at,
            updated_by: None,
            version,
            when: when.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for YggApprovalRule {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("approver")?;
        let field_1 = fields.required("basis_version")?;
        let field_2 = fields.required("created_at")?;
        let field_3 = fields.optional("created_by")?;
        let field_4 = fields.required("enabled")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("reason")?;
        let field_7 = fields.required("seeded")?;
        let field_8 = fields.required("updated_at")?;
        let field_9 = fields.optional("updated_by")?;
        let field_10 = fields.required("version")?;
        let field_11 = fields.required("when")?;
        let rest = fields.rest()?;
        Ok(Self {
            approver: field_0,
            basis_version: field_1,
            created_at: field_2,
            created_by: field_3,
            enabled: field_4,
            id: field_5,
            reason: field_6,
            seeded: field_7,
            updated_at: field_8,
            updated_by: field_9,
            version: field_10,
            when: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for YggApprovalRule {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("approver", &self.approver)?;
        out.put("basis_version", &self.basis_version)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "created_by", &self.created_by)?;
        out.put("enabled", &self.enabled)?;
        out.put("id", &self.id)?;
        out.put("reason", &self.reason)?;
        out.put("seeded", &self.seeded)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::put_some(out, "updated_by", &self.updated_by)?;
        out.put("version", &self.version)?;
        out.put("when", &self.when)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for YggApprovalRule {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for YggApprovalRule {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

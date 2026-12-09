// this file is @generated
use super::{rule_action::RuleAction, rule_snapshot::RuleSnapshot};

/// One change of one rule: who, when, from what to what.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RuleHistoryEntry {
    pub action: RuleAction,

    pub after: Option<RuleSnapshot>,

    pub at: chrono::DateTime<chrono::Utc>,

    pub before: Option<RuleSnapshot>,

    /// Absent on a seeded rule.
    pub by: Option<uuid::Uuid>,

    pub id: uuid::Uuid,

    pub rule_id: uuid::Uuid,

    /// The rule's version after the change; its last version on a delete.
    pub version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RuleHistoryEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<RuleAction>,
        at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        rule_id: uuid::Uuid,
        version: i32,
    ) -> Self {
        Self {
            action: action.into(),
            after: None,
            at,
            before: None,
            by: None,
            id,
            rule_id,
            version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RuleHistoryEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.optional("after")?;
        let field_2 = fields.required("at")?;
        let field_3 = fields.optional("before")?;
        let field_4 = fields.optional("by")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("rule_id")?;
        let field_7 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            after: field_1,
            at: field_2,
            before: field_3,
            by: field_4,
            id: field_5,
            rule_id: field_6,
            version: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RuleHistoryEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        crate::models::codec::put_some(out, "after", &self.after)?;
        out.put("at", &self.at)?;
        crate::models::codec::put_some(out, "before", &self.before)?;
        crate::models::codec::put_some(out, "by", &self.by)?;
        out.put("id", &self.id)?;
        out.put("rule_id", &self.rule_id)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RuleHistoryEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RuleHistoryEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

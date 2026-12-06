// this file is @generated
use super::ending_access_ref::EndingAccessRef;

/// What the top-bar button of a member shows. Counts only: nothing here names a
/// requester, a reason or an approver.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AccessRequestSummary {
    /// Access written by the caller's requests that ends within 7 days, soonest
    /// first.
    pub ending_soon: Vec<EndingAccessRef>,

    /// Requests the caller opened that are not finished.
    pub mine_open: i32,

    /// When any request the caller opened last changed: the console compares it
    /// with the last time they looked.
    pub mine_updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Open requests of other members the caller could decide.
    pub to_review: i32,

    /// Of those, the ones that expire within 48 hours.
    pub to_review_closing_soon: i32,

    /// Open requests on a scope the caller can grant on (`grant:create`
    /// covering it) that they are not eligible to decide, so someone with more
    /// access has to. Zero for a caller who cannot grant there; never names
    /// that someone.
    pub to_review_hidden_need_owner: i32,

    /// Of those, the ones under the stricter rule of sensitive access.
    pub to_review_sensitive: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AccessRequestSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ending_soon: Vec<EndingAccessRef>,
        mine_open: i32,
        to_review: i32,
        to_review_closing_soon: i32,
        to_review_hidden_need_owner: i32,
        to_review_sensitive: i32,
    ) -> Self {
        Self {
            ending_soon,
            mine_open,
            mine_updated_at: None,
            to_review,
            to_review_closing_soon,
            to_review_hidden_need_owner,
            to_review_sensitive,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AccessRequestSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("ending_soon")?;
        let field_1 = fields.required("mine_open")?;
        let field_2 = fields.optional("mine_updated_at")?;
        let field_3 = fields.required("to_review")?;
        let field_4 = fields.required("to_review_closing_soon")?;
        let field_5 = fields.required("to_review_hidden_need_owner")?;
        let field_6 = fields.required("to_review_sensitive")?;
        let rest = fields.rest()?;
        Ok(Self {
            ending_soon: field_0,
            mine_open: field_1,
            mine_updated_at: field_2,
            to_review: field_3,
            to_review_closing_soon: field_4,
            to_review_hidden_need_owner: field_5,
            to_review_sensitive: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AccessRequestSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("ending_soon", &self.ending_soon)?;
        out.put("mine_open", &self.mine_open)?;
        crate::models::codec::put_some(out, "mine_updated_at", &self.mine_updated_at)?;
        out.put("to_review", &self.to_review)?;
        out.put("to_review_closing_soon", &self.to_review_closing_soon)?;
        out.put(
            "to_review_hidden_need_owner",
            &self.to_review_hidden_need_owner,
        )?;
        out.put("to_review_sensitive", &self.to_review_sensitive)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AccessRequestSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AccessRequestSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

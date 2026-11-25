// this file is @generated
use super::{cut_owner::CutOwner, declared_by::DeclaredBy};

/// A cut declaration (#5723): the object the cut was written to, who owns the
/// cut, and why. The cut is what the operator reconciles into a closed path.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EdgeCut {
    pub cut_at: chrono::DateTime<chrono::Utc>,

    /// Who cut it, for a cut the organization owns. A platform cut does not
    /// name the administrator to the organization.
    pub cut_by: Option<String>,

    pub declaration: DeclaredBy,

    pub owner: CutOwner,

    pub reason: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EdgeCut {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cut_at: chrono::DateTime<chrono::Utc>,
        declaration: DeclaredBy,
        owner: impl Into<CutOwner>,
        reason: impl Into<String>,
    ) -> Self {
        Self {
            cut_at,
            cut_by: None,
            declaration,
            owner: owner.into(),
            reason: reason.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EdgeCut {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("cut_at")?;
        let field_1 = fields.optional("cut_by")?;
        let field_2 = fields.required("declaration")?;
        let field_3 = fields.required("owner")?;
        let field_4 = fields.required("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            cut_at: field_0,
            cut_by: field_1,
            declaration: field_2,
            owner: field_3,
            reason: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EdgeCut {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("cut_at", &self.cut_at)?;
        crate::models::codec::put_some(out, "cut_by", &self.cut_by)?;
        out.put("declaration", &self.declaration)?;
        out.put("owner", &self.owner)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EdgeCut {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EdgeCut {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

// this file is @generated
use super::{
    change_ref::ChangeRef, design_diff_row::DesignDiffRow, design_screen_ref::DesignScreenRef,
    design_side::DesignSide,
};

/// Change › Design (`GET …/changes/{id}/design`).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChangeDesignView {
    pub after: DesignSide,

    pub before: DesignSide,

    pub change: ChangeRef,

    pub rows: Vec<DesignDiffRow>,

    pub screens: Vec<DesignScreenRef>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChangeDesignView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        after: DesignSide,
        before: DesignSide,
        change: ChangeRef,
        rows: Vec<DesignDiffRow>,
        screens: Vec<DesignScreenRef>,
    ) -> Self {
        Self {
            after,
            before,
            change,
            rows,
            screens,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChangeDesignView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("after")?;
        let field_1 = fields.required("before")?;
        let field_2 = fields.required("change")?;
        let field_3 = fields.required("rows")?;
        let field_4 = fields.required("screens")?;
        let rest = fields.rest()?;
        Ok(Self {
            after: field_0,
            before: field_1,
            change: field_2,
            rows: field_3,
            screens: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChangeDesignView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("after", &self.after)?;
        out.put("before", &self.before)?;
        out.put("change", &self.change)?;
        out.put("rows", &self.rows)?;
        out.put("screens", &self.screens)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChangeDesignView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChangeDesignView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

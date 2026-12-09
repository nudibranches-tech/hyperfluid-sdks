// this file is @generated
use super::{
    capability_view::CapabilityView, edge::Edge, example_state::ExampleState, interface::Interface,
    item_origin::ItemOrigin, item_record::ItemRecord, part_view::PartView, resource::Resource,
    spec::Spec, spec_file::SpecFile,
};

/// The Spec of a product at one commit, read from its repository.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SpecView {
    pub capabilities: Vec<CapabilityView>,

    /// The commit the Spec was read at.
    pub commit_sha: String,

    /// Where the Parts `yggdrasil.yaml` builds and the Parts `nodes.yaml` declares differ, one line
    /// each (`parts_drift`). Shown beside the Spec; it never blocks a Change.
    pub drift: Vec<String>,

    pub edges: Vec<Edge>,

    /// What the runs of Preview say about each Example: only a run the console made makes one Checked.
    pub examples: Vec<ExampleState>,

    pub files: Vec<SpecFile>,

    pub interfaces: Vec<Interface>,

    /// Everything wrong in the files.
    pub issues: Vec<String>,

    /// Every item of the Spec with the file it is written in: what lets a reader group the items
    /// by capability (a capability's `spec_path` and `technical_path` are those files).
    pub items: Vec<ItemRecord>,

    /// Where each item comes from: the versions that added and changed it, and since which release.
    pub origins: Vec<ItemOrigin>,

    pub parts: Vec<PartView>,

    pub resources: Vec<Resource>,

    pub spec: Spec,

    pub spec_hash: String,

    /// The Spec version of `main` at that commit; absent for the head of a Change's branch.
    pub version: Option<i32>,

    /// The Spec versions the product records, oldest first: the ones a reader may open.
    pub versions: Vec<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SpecView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        capabilities: Vec<CapabilityView>,
        commit_sha: impl Into<String>,
        drift: Vec<String>,
        edges: Vec<Edge>,
        examples: Vec<ExampleState>,
        files: Vec<SpecFile>,
        interfaces: Vec<Interface>,
        issues: Vec<String>,
        items: Vec<ItemRecord>,
        origins: Vec<ItemOrigin>,
        parts: Vec<PartView>,
        resources: Vec<Resource>,
        spec: Spec,
        spec_hash: impl Into<String>,
        versions: Vec<i32>,
    ) -> Self {
        Self {
            capabilities,
            commit_sha: commit_sha.into(),
            drift,
            edges,
            examples,
            files,
            interfaces,
            issues,
            items,
            origins,
            parts,
            resources,
            spec,
            spec_hash: spec_hash.into(),
            version: None,
            versions,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SpecView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("capabilities")?;
        let field_1 = fields.required("commit_sha")?;
        let field_2 = fields.required("drift")?;
        let field_3 = fields.required("edges")?;
        let field_4 = fields.required("examples")?;
        let field_5 = fields.required("files")?;
        let field_6 = fields.required("interfaces")?;
        let field_7 = fields.required("issues")?;
        let field_8 = fields.required("items")?;
        let field_9 = fields.required("origins")?;
        let field_10 = fields.required("parts")?;
        let field_11 = fields.required("resources")?;
        let field_12 = fields.required("spec")?;
        let field_13 = fields.required("spec_hash")?;
        let field_14 = fields.optional("version")?;
        let field_15 = fields.required("versions")?;
        let rest = fields.rest()?;
        Ok(Self {
            capabilities: field_0,
            commit_sha: field_1,
            drift: field_2,
            edges: field_3,
            examples: field_4,
            files: field_5,
            interfaces: field_6,
            issues: field_7,
            items: field_8,
            origins: field_9,
            parts: field_10,
            resources: field_11,
            spec: field_12,
            spec_hash: field_13,
            version: field_14,
            versions: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SpecView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("capabilities", &self.capabilities)?;
        out.put("commit_sha", &self.commit_sha)?;
        out.put("drift", &self.drift)?;
        out.put("edges", &self.edges)?;
        out.put("examples", &self.examples)?;
        out.put("files", &self.files)?;
        out.put("interfaces", &self.interfaces)?;
        out.put("issues", &self.issues)?;
        out.put("items", &self.items)?;
        out.put("origins", &self.origins)?;
        out.put("parts", &self.parts)?;
        out.put("resources", &self.resources)?;
        out.put("spec", &self.spec)?;
        out.put("spec_hash", &self.spec_hash)?;
        crate::models::codec::put_some(out, "version", &self.version)?;
        out.put("versions", &self.versions)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SpecView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SpecView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

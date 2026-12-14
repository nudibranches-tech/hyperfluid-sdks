// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The next step of a Change, in the order they are tried.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<NextStep>))]
public readonly partial record struct NextStep(string Value) : IStringEnum<NextStep>
{
    /// <summary><c>describe</c></summary>
    public static NextStep Describe { get; } = new("describe");

    /// <summary><c>fix_spec</c></summary>
    public static NextStep FixSpec { get; } = new("fix_spec");

    /// <summary><c>resolve_conflict</c></summary>
    public static NextStep ResolveConflict { get; } = new("resolve_conflict");

    /// <summary><c>plan</c></summary>
    public static NextStep Plan { get; } = new("plan");

    /// <summary><c>update_plan</c></summary>
    public static NextStep UpdatePlan { get; } = new("update_plan");

    /// <summary><c>build</c></summary>
    public static NextStep Build { get; } = new("build");

    /// <summary><c>wait_run</c></summary>
    public static NextStep WaitRun { get; } = new("wait_run");

    /// <summary><c>wait_build</c></summary>
    public static NextStep WaitBuild { get; } = new("wait_build");

    /// <summary><c>fix_build</c></summary>
    public static NextStep FixBuild { get; } = new("fix_build");

    /// <summary><c>wait_preview</c></summary>
    public static NextStep WaitPreview { get; } = new("wait_preview");

    /// <summary><c>fix_preview</c></summary>
    public static NextStep FixPreview { get; } = new("fix_preview");

    /// <summary><c>fix_checks</c></summary>
    public static NextStep FixChecks { get; } = new("fix_checks");

    /// <summary><c>submit</c></summary>
    public static NextStep Submit { get; } = new("submit");

    /// <summary><c>review</c></summary>
    public static NextStep Review { get; } = new("review");

    /// <summary><c>apply</c></summary>
    public static NextStep Apply { get; } = new("apply");

    /// <summary><c>wait_apply</c></summary>
    public static NextStep WaitApply { get; } = new("wait_apply");

    /// <summary><c>release</c></summary>
    public static NextStep Release { get; } = new("release");

    /// <summary><c>stage</c></summary>
    public static NextStep Stage { get; } = new("stage");

    /// <summary><c>sign_off</c></summary>
    public static NextStep SignOff { get; } = new("sign_off");

    /// <summary><c>promote</c></summary>
    public static NextStep Promote { get; } = new("promote");

    /// <summary><c>done</c></summary>
    public static NextStep Done { get; } = new("done");

    /// <summary><c>review_proposals</c></summary>
    public static NextStep ReviewProposals { get; } = new("review_proposals");

    /// <summary><c>write_needs</c></summary>
    public static NextStep WriteNeeds { get; } = new("write_needs");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "describe"
                or "fix_spec"
                or "resolve_conflict"
                or "plan"
                or "update_plan"
                or "build"
                or "wait_run"
                or "wait_build"
                or "fix_build"
                or "wait_preview"
                or "fix_preview"
                or "fix_checks"
                or "submit"
                or "review"
                or "apply"
                or "wait_apply"
                or "release"
                or "stage"
                or "sign_off"
                or "promote"
                or "done"
                or "review_proposals"
                or "write_needs";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>describe</c></summary>
        public const string Describe = "describe";

        /// <summary><c>fix_spec</c></summary>
        public const string FixSpec = "fix_spec";

        /// <summary><c>resolve_conflict</c></summary>
        public const string ResolveConflict = "resolve_conflict";

        /// <summary><c>plan</c></summary>
        public const string Plan = "plan";

        /// <summary><c>update_plan</c></summary>
        public const string UpdatePlan = "update_plan";

        /// <summary><c>build</c></summary>
        public const string Build = "build";

        /// <summary><c>wait_run</c></summary>
        public const string WaitRun = "wait_run";

        /// <summary><c>wait_build</c></summary>
        public const string WaitBuild = "wait_build";

        /// <summary><c>fix_build</c></summary>
        public const string FixBuild = "fix_build";

        /// <summary><c>wait_preview</c></summary>
        public const string WaitPreview = "wait_preview";

        /// <summary><c>fix_preview</c></summary>
        public const string FixPreview = "fix_preview";

        /// <summary><c>fix_checks</c></summary>
        public const string FixChecks = "fix_checks";

        /// <summary><c>submit</c></summary>
        public const string Submit = "submit";

        /// <summary><c>review</c></summary>
        public const string Review = "review";

        /// <summary><c>apply</c></summary>
        public const string Apply = "apply";

        /// <summary><c>wait_apply</c></summary>
        public const string WaitApply = "wait_apply";

        /// <summary><c>release</c></summary>
        public const string Release = "release";

        /// <summary><c>stage</c></summary>
        public const string Stage = "stage";

        /// <summary><c>sign_off</c></summary>
        public const string SignOff = "sign_off";

        /// <summary><c>promote</c></summary>
        public const string Promote = "promote";

        /// <summary><c>done</c></summary>
        public const string Done = "done";

        /// <summary><c>review_proposals</c></summary>
        public const string ReviewProposals = "review_proposals";

        /// <summary><c>write_needs</c></summary>
        public const string WriteNeeds = "write_needs";
    }

    static NextStep IStringEnum<NextStep>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator NextStep(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

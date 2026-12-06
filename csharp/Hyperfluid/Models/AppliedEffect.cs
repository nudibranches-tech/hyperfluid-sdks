// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What applying an approved permission or role request did to the access of
/// the requester (ADR-0077 cycle 2, B6). Stored in <c>requests.result</c> as
/// <c>applied_effect</c>, so the response tells the truth instead of the console
/// recomputing it from the clock.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AppliedEffect>))]
public readonly partial record struct AppliedEffect(string Value) : IStringEnum<AppliedEffect>
{
    /// <summary><c>created</c></summary>
    public static AppliedEffect Created { get; } = new("created");

    /// <summary><c>extended</c></summary>
    public static AppliedEffect Extended { get; } = new("extended");

    /// <summary><c>made_permanent</c></summary>
    public static AppliedEffect MadePermanent { get; } = new("made_permanent");

    /// <summary><c>already_held</c></summary>
    public static AppliedEffect AlreadyHeld { get; } = new("already_held");

    /// <summary><c>org_wide_role</c></summary>
    public static AppliedEffect OrgWideRole { get; } = new("org_wide_role");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "created" or "extended" or "made_permanent" or "already_held" or "org_wide_role";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>created</c></summary>
        public const string Created = "created";

        /// <summary><c>extended</c></summary>
        public const string Extended = "extended";

        /// <summary><c>made_permanent</c></summary>
        public const string MadePermanent = "made_permanent";

        /// <summary><c>already_held</c></summary>
        public const string AlreadyHeld = "already_held";

        /// <summary><c>org_wide_role</c></summary>
        public const string OrgWideRole = "org_wide_role";
    }

    static AppliedEffect IStringEnum<AppliedEffect>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AppliedEffect(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

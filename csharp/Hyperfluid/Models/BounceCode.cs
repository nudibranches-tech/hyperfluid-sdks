// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why an apply was sent back.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BounceCode>))]
public readonly partial record struct BounceCode(string Value) : IStringEnum<BounceCode>
{
    /// <summary><c>code_conflict</c></summary>
    public static BounceCode CodeConflict { get; } = new("code_conflict");

    /// <summary><c>build_failed</c></summary>
    public static BounceCode BuildFailed { get; } = new("build_failed");

    /// <summary><c>checks_failed</c></summary>
    public static BounceCode ChecksFailed { get; } = new("checks_failed");

    /// <summary><c>item_conflict</c></summary>
    public static BounceCode ItemConflict { get; } = new("item_conflict");

    /// <summary><c>approvals_moved</c></summary>
    public static BounceCode ApprovalsMoved { get; } = new("approvals_moved");

    /// <summary><c>not_applicable</c></summary>
    public static BounceCode NotApplicable { get; } = new("not_applicable");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "code_conflict"
                or "build_failed"
                or "checks_failed"
                or "item_conflict"
                or "approvals_moved"
                or "not_applicable";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>code_conflict</c></summary>
        public const string CodeConflict = "code_conflict";

        /// <summary><c>build_failed</c></summary>
        public const string BuildFailed = "build_failed";

        /// <summary><c>checks_failed</c></summary>
        public const string ChecksFailed = "checks_failed";

        /// <summary><c>item_conflict</c></summary>
        public const string ItemConflict = "item_conflict";

        /// <summary><c>approvals_moved</c></summary>
        public const string ApprovalsMoved = "approvals_moved";

        /// <summary><c>not_applicable</c></summary>
        public const string NotApplicable = "not_applicable";
    }

    static BounceCode IStringEnum<BounceCode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BounceCode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

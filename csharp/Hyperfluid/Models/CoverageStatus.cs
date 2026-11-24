// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CoverageStatus>))]
public readonly partial record struct CoverageStatus(string Value) : IStringEnum<CoverageStatus>
{
    /// <summary><c>planned</c></summary>
    public static CoverageStatus Planned { get; } = new("planned");

    /// <summary><c>not_applicable</c></summary>
    public static CoverageStatus NotApplicable { get; } = new("not_applicable");

    /// <summary><c>out_of_scope</c></summary>
    public static CoverageStatus OutOfScope { get; } = new("out_of_scope");

    /// <summary><c>in_progress</c></summary>
    public static CoverageStatus InProgress { get; } = new("in_progress");

    /// <summary><c>covered</c></summary>
    public static CoverageStatus Covered { get; } = new("covered");

    /// <summary><c>candidate</c></summary>
    public static CoverageStatus Candidate { get; } = new("candidate");

    /// <summary><c>blocked</c></summary>
    public static CoverageStatus Blocked { get; } = new("blocked");

    /// <summary><c>deferred</c></summary>
    public static CoverageStatus Deferred { get; } = new("deferred");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "planned"
                or "not_applicable"
                or "out_of_scope"
                or "in_progress"
                or "covered"
                or "candidate"
                or "blocked"
                or "deferred";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>planned</c></summary>
        public const string Planned = "planned";

        /// <summary><c>not_applicable</c></summary>
        public const string NotApplicable = "not_applicable";

        /// <summary><c>out_of_scope</c></summary>
        public const string OutOfScope = "out_of_scope";

        /// <summary><c>in_progress</c></summary>
        public const string InProgress = "in_progress";

        /// <summary><c>covered</c></summary>
        public const string Covered = "covered";

        /// <summary><c>candidate</c></summary>
        public const string Candidate = "candidate";

        /// <summary><c>blocked</c></summary>
        public const string Blocked = "blocked";

        /// <summary><c>deferred</c></summary>
        public const string Deferred = "deferred";
    }

    static CoverageStatus IStringEnum<CoverageStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CoverageStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

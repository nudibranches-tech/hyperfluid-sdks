// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What wrote a triage event.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamTriageEventKind>))]
public readonly partial record struct RedTeamTriageEventKind(string Value) : IStringEnum<RedTeamTriageEventKind>
{
    /// <summary><c>triage</c></summary>
    public static RedTeamTriageEventKind Triage { get; } = new("triage");

    /// <summary><c>owner_validation</c></summary>
    public static RedTeamTriageEventKind OwnerValidation { get; } = new("owner_validation");

    /// <summary><c>expiry</c></summary>
    public static RedTeamTriageEventKind Expiry { get; } = new("expiry");

    /// <summary><c>reopen</c></summary>
    public static RedTeamTriageEventKind Reopen { get; } = new("reopen");

    /// <summary><c>verdict_change</c></summary>
    public static RedTeamTriageEventKind VerdictChange { get; } = new("verdict_change");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "triage" or "owner_validation" or "expiry" or "reopen" or "verdict_change";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>triage</c></summary>
        public const string Triage = "triage";

        /// <summary><c>owner_validation</c></summary>
        public const string OwnerValidation = "owner_validation";

        /// <summary><c>expiry</c></summary>
        public const string Expiry = "expiry";

        /// <summary><c>reopen</c></summary>
        public const string Reopen = "reopen";

        /// <summary><c>verdict_change</c></summary>
        public const string VerdictChange = "verdict_change";
    }

    static RedTeamTriageEventKind IStringEnum<RedTeamTriageEventKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamTriageEventKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

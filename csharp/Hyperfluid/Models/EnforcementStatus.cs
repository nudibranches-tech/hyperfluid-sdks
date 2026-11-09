// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EnforcementStatus>))]
public readonly partial record struct EnforcementStatus(string Value) : IStringEnum<EnforcementStatus>
{
    /// <summary><c>pending_grace</c></summary>
    public static EnforcementStatus PendingGrace { get; } = new("pending_grace");

    /// <summary><c>active</c></summary>
    public static EnforcementStatus Active { get; } = new("active");

    /// <summary><c>dry_run</c></summary>
    public static EnforcementStatus DryRun { get; } = new("dry_run");

    /// <summary><c>suppressed</c></summary>
    public static EnforcementStatus Suppressed { get; } = new("suppressed");

    /// <summary><c>released</c></summary>
    public static EnforcementStatus Released { get; } = new("released");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending_grace" or "active" or "dry_run" or "suppressed" or "released";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending_grace</c></summary>
        public const string PendingGrace = "pending_grace";

        /// <summary><c>active</c></summary>
        public const string Active = "active";

        /// <summary><c>dry_run</c></summary>
        public const string DryRun = "dry_run";

        /// <summary><c>suppressed</c></summary>
        public const string Suppressed = "suppressed";

        /// <summary><c>released</c></summary>
        public const string Released = "released";
    }

    static EnforcementStatus IStringEnum<EnforcementStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EnforcementStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

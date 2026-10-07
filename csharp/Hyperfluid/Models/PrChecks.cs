// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Rolled-up CI status for a PR, derived from GitHub's <c>statusCheckRollup</c>.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PrChecks>))]
public readonly partial record struct PrChecks(string Value) : IStringEnum<PrChecks>
{
    /// <summary><c>none</c></summary>
    public static PrChecks None { get; } = new("none");

    /// <summary><c>pending</c></summary>
    public static PrChecks Pending { get; } = new("pending");

    /// <summary><c>success</c></summary>
    public static PrChecks Success { get; } = new("success");

    /// <summary><c>failure</c></summary>
    public static PrChecks Failure { get; } = new("failure");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "none" or "pending" or "success" or "failure";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>none</c></summary>
        public const string None = "none";

        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>success</c></summary>
        public const string Success = "success";

        /// <summary><c>failure</c></summary>
        public const string Failure = "failure";
    }

    static PrChecks IStringEnum<PrChecks>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PrChecks(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Verdict>))]
public readonly partial record struct Verdict(string Value) : IStringEnum<Verdict>
{
    /// <summary><c>confirmed</c></summary>
    public static Verdict Confirmed { get; } = new("confirmed");

    /// <summary><c>needs_validation</c></summary>
    public static Verdict NeedsValidation { get; } = new("needs_validation");

    /// <summary><c>rejected</c></summary>
    public static Verdict Rejected { get; } = new("rejected");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "confirmed" or "needs_validation" or "rejected";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>confirmed</c></summary>
        public const string Confirmed = "confirmed";

        /// <summary><c>needs_validation</c></summary>
        public const string NeedsValidation = "needs_validation";

        /// <summary><c>rejected</c></summary>
        public const string Rejected = "rejected";
    }

    static Verdict IStringEnum<Verdict>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Verdict(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

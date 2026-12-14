// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a CronJob does when a run is still going at the next scheduled time.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CronConcurrencyPolicy>))]
public readonly partial record struct CronConcurrencyPolicy(string Value) : IStringEnum<CronConcurrencyPolicy>
{
    /// <summary><c>Allow</c></summary>
    public static CronConcurrencyPolicy Allow { get; } = new("Allow");

    /// <summary><c>Forbid</c></summary>
    public static CronConcurrencyPolicy Forbid { get; } = new("Forbid");

    /// <summary><c>Replace</c></summary>
    public static CronConcurrencyPolicy Replace { get; } = new("Replace");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Allow" or "Forbid" or "Replace";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Allow</c></summary>
        public const string Allow = "Allow";

        /// <summary><c>Forbid</c></summary>
        public const string Forbid = "Forbid";

        /// <summary><c>Replace</c></summary>
        public const string Replace = "Replace";
    }

    static CronConcurrencyPolicy IStringEnum<CronConcurrencyPolicy>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CronConcurrencyPolicy(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// An Example's state over all its evidence (tests and Staging checks) at a Spec version:
/// Passing when the latest evidence passed and none failed, Failing when any failed, Not tested
/// when nothing ran it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ExampleEvidence>))]
public readonly partial record struct ExampleEvidence(string Value) : IStringEnum<ExampleEvidence>
{
    /// <summary><c>passing</c></summary>
    public static ExampleEvidence Passing { get; } = new("passing");

    /// <summary><c>failing</c></summary>
    public static ExampleEvidence Failing { get; } = new("failing");

    /// <summary><c>not_tested</c></summary>
    public static ExampleEvidence NotTested { get; } = new("not_tested");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "passing" or "failing" or "not_tested";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>passing</c></summary>
        public const string Passing = "passing";

        /// <summary><c>failing</c></summary>
        public const string Failing = "failing";

        /// <summary><c>not_tested</c></summary>
        public const string NotTested = "not_tested";
    }

    static ExampleEvidence IStringEnum<ExampleEvidence>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ExampleEvidence(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a release carries no check for an Example, for the console to name and to point at what
/// to change.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<UnwrittenReason>))]
public readonly partial record struct UnwrittenReason(string Value) : IStringEnum<UnwrittenReason>
{
    /// <summary><c>no_data</c></summary>
    public static UnwrittenReason NoData { get; } = new("no_data");

    /// <summary><c>no_model</c></summary>
    public static UnwrittenReason NoModel { get; } = new("no_model");

    /// <summary><c>no_answer</c></summary>
    public static UnwrittenReason NoAnswer { get; } = new("no_answer");

    /// <summary><c>refused</c></summary>
    public static UnwrittenReason Refused { get; } = new("refused");

    /// <summary><c>not_in_time</c></summary>
    public static UnwrittenReason NotInTime { get; } = new("not_in_time");

    /// <summary><c>unreadable</c></summary>
    public static UnwrittenReason Unreadable { get; } = new("unreadable");

    /// <summary><c>other</c></summary>
    public static UnwrittenReason Other { get; } = new("other");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "no_data" or "no_model" or "no_answer" or "refused" or "not_in_time" or "unreadable" or "other";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>no_data</c></summary>
        public const string NoData = "no_data";

        /// <summary><c>no_model</c></summary>
        public const string NoModel = "no_model";

        /// <summary><c>no_answer</c></summary>
        public const string NoAnswer = "no_answer";

        /// <summary><c>refused</c></summary>
        public const string Refused = "refused";

        /// <summary><c>not_in_time</c></summary>
        public const string NotInTime = "not_in_time";

        /// <summary><c>unreadable</c></summary>
        public const string Unreadable = "unreadable";

        /// <summary><c>other</c></summary>
        public const string Other = "other";
    }

    static UnwrittenReason IStringEnum<UnwrittenReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator UnwrittenReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

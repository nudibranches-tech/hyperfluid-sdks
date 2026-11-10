// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<QuestionKind>))]
public readonly partial record struct QuestionKind(string Value) : IStringEnum<QuestionKind>
{
    /// <summary><c>choice</c></summary>
    public static QuestionKind Choice { get; } = new("choice");

    /// <summary><c>noul</c></summary>
    public static QuestionKind Noul { get; } = new("noul");

    /// <summary><c>score</c></summary>
    public static QuestionKind Score { get; } = new("score");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "choice" or "noul" or "score";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>choice</c></summary>
        public const string Choice = "choice";

        /// <summary><c>noul</c></summary>
        public const string Noul = "noul";

        /// <summary><c>score</c></summary>
        public const string Score = "score";
    }

    static QuestionKind IStringEnum<QuestionKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator QuestionKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

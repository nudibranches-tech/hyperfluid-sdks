// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who set a ceiling, and therefore who may change it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BudgetAuthor>))]
public readonly partial record struct BudgetAuthor(string Value) : IStringEnum<BudgetAuthor>
{
    /// <summary><c>platform</c></summary>
    public static BudgetAuthor Platform { get; } = new("platform");

    /// <summary><c>organization</c></summary>
    public static BudgetAuthor Organization { get; } = new("organization");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "platform" or "organization";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";

        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";
    }

    static BudgetAuthor IStringEnum<BudgetAuthor>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BudgetAuthor(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

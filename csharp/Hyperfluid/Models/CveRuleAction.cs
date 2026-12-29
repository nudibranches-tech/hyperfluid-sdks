// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a member did to a CVE policy rule of their organization.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CveRuleAction>))]
public readonly partial record struct CveRuleAction(string Value) : IStringEnum<CveRuleAction>
{
    /// <summary><c>created</c></summary>
    public static CveRuleAction Created { get; } = new("created");

    /// <summary><c>updated</c></summary>
    public static CveRuleAction Updated { get; } = new("updated");

    /// <summary><c>deleted</c></summary>
    public static CveRuleAction Deleted { get; } = new("deleted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "created" or "updated" or "deleted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>created</c></summary>
        public const string Created = "created";

        /// <summary><c>updated</c></summary>
        public const string Updated = "updated";

        /// <summary><c>deleted</c></summary>
        public const string Deleted = "deleted";
    }

    static CveRuleAction IStringEnum<CveRuleAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CveRuleAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

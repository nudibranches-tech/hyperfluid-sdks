// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What an approval covers (ADR-0060 D7): the Spec layers bind to the hash of the items a Change
/// touches in a node, <c>code</c> to the commit, <c>plan</c> to the Plan's hash.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Layer>))]
public readonly partial record struct Layer(string Value) : IStringEnum<Layer>
{
    /// <summary><c>functional</c></summary>
    public static Layer Functional { get; } = new("functional");

    /// <summary><c>technical</c></summary>
    public static Layer Technical { get; } = new("technical");

    /// <summary><c>infra</c></summary>
    public static Layer Infra { get; } = new("infra");

    /// <summary><c>code</c></summary>
    public static Layer Code { get; } = new("code");

    /// <summary><c>plan</c></summary>
    public static Layer Plan { get; } = new("plan");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "functional" or "technical" or "infra" or "code" or "plan";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>functional</c></summary>
        public const string Functional = "functional";

        /// <summary><c>technical</c></summary>
        public const string Technical = "technical";

        /// <summary><c>infra</c></summary>
        public const string Infra = "infra";

        /// <summary><c>code</c></summary>
        public const string Code = "code";

        /// <summary><c>plan</c></summary>
        public const string Plan = "plan";
    }

    static Layer IStringEnum<Layer>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Layer(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

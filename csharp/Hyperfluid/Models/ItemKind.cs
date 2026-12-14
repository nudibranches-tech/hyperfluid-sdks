// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ItemKind>))]
public readonly partial record struct ItemKind(string Value) : IStringEnum<ItemKind>
{
    /// <summary><c>purpose</c></summary>
    public static ItemKind Purpose { get; } = new("purpose");

    /// <summary><c>need</c></summary>
    public static ItemKind Need { get; } = new("need");

    /// <summary><c>example</c></summary>
    public static ItemKind Example { get; } = new("example");

    /// <summary><c>rule</c></summary>
    public static ItemKind Rule { get; } = new("rule");

    /// <summary><c>access</c></summary>
    public static ItemKind Access { get; } = new("access");

    /// <summary><c>screen</c></summary>
    public static ItemKind Screen { get; } = new("screen");

    /// <summary><c>entity</c></summary>
    public static ItemKind Entity { get; } = new("entity");

    /// <summary><c>state_machine</c></summary>
    public static ItemKind StateMachine { get; } = new("state_machine");

    /// <summary><c>hook</c></summary>
    public static ItemKind Hook { get; } = new("hook");

    /// <summary><c>interface</c></summary>
    public static ItemKind Interface { get; } = new("interface");

    /// <summary><c>decision</c></summary>
    public static ItemKind Decision { get; } = new("decision");

    /// <summary><c>provides</c></summary>
    public static ItemKind Provides { get; } = new("provides");

    /// <summary><c>uses</c></summary>
    public static ItemKind Uses { get; } = new("uses");

    /// <summary><c>resource</c></summary>
    public static ItemKind Resource { get; } = new("resource");

    /// <summary><c>stores_in</c></summary>
    public static ItemKind StoresIn { get; } = new("stores_in");

    /// <summary><c>role</c></summary>
    public static ItemKind Role { get; } = new("role");

    /// <summary><c>journey</c></summary>
    public static ItemKind Journey { get; } = new("journey");

    /// <summary><c>term</c></summary>
    public static ItemKind Term { get; } = new("term");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "purpose"
                or "need"
                or "example"
                or "rule"
                or "access"
                or "screen"
                or "entity"
                or "state_machine"
                or "hook"
                or "interface"
                or "decision"
                or "provides"
                or "uses"
                or "resource"
                or "stores_in"
                or "role"
                or "journey"
                or "term";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>purpose</c></summary>
        public const string Purpose = "purpose";

        /// <summary><c>need</c></summary>
        public const string Need = "need";

        /// <summary><c>example</c></summary>
        public const string Example = "example";

        /// <summary><c>rule</c></summary>
        public const string Rule = "rule";

        /// <summary><c>access</c></summary>
        public const string Access = "access";

        /// <summary><c>screen</c></summary>
        public const string Screen = "screen";

        /// <summary><c>entity</c></summary>
        public const string Entity = "entity";

        /// <summary><c>state_machine</c></summary>
        public const string StateMachine = "state_machine";

        /// <summary><c>hook</c></summary>
        public const string Hook = "hook";

        /// <summary><c>interface</c></summary>
        public const string Interface = "interface";

        /// <summary><c>decision</c></summary>
        public const string Decision = "decision";

        /// <summary><c>provides</c></summary>
        public const string Provides = "provides";

        /// <summary><c>uses</c></summary>
        public const string Uses = "uses";

        /// <summary><c>resource</c></summary>
        public const string Resource = "resource";

        /// <summary><c>stores_in</c></summary>
        public const string StoresIn = "stores_in";

        /// <summary><c>role</c></summary>
        public const string Role = "role";

        /// <summary><c>journey</c></summary>
        public const string Journey = "journey";

        /// <summary><c>term</c></summary>
        public const string Term = "term";
    }

    static ItemKind IStringEnum<ItemKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ItemKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

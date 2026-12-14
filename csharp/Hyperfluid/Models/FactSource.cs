// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a fact was read.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<FactSource>))]
public readonly partial record struct FactSource(string Value) : IStringEnum<FactSource>
{
    /// <summary><c>settings</c></summary>
    public static FactSource Settings { get; } = new("settings");

    /// <summary><c>spec</c></summary>
    public static FactSource Spec { get; } = new("spec");

    /// <summary><c>dockerfile</c></summary>
    public static FactSource Dockerfile { get; } = new("dockerfile");

    /// <summary><c>migrations</c></summary>
    public static FactSource Migrations { get; } = new("migrations");

    /// <summary><c>template</c></summary>
    public static FactSource Template { get; } = new("template");

    /// <summary><c>release</c></summary>
    public static FactSource Release { get; } = new("release");

    /// <summary><c>platform</c></summary>
    public static FactSource Platform { get; } = new("platform");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "settings" or "spec" or "dockerfile" or "migrations" or "template" or "release" or "platform";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>settings</c></summary>
        public const string Settings = "settings";

        /// <summary><c>spec</c></summary>
        public const string Spec = "spec";

        /// <summary><c>dockerfile</c></summary>
        public const string Dockerfile = "dockerfile";

        /// <summary><c>migrations</c></summary>
        public const string Migrations = "migrations";

        /// <summary><c>template</c></summary>
        public const string Template = "template";

        /// <summary><c>release</c></summary>
        public const string Release = "release";

        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";
    }

    static FactSource IStringEnum<FactSource>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator FactSource(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

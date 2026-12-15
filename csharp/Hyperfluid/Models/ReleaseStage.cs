// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where the release that carries an applied Change stands.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ReleaseStage>))]
public readonly partial record struct ReleaseStage(string Value) : IStringEnum<ReleaseStage>
{
    /// <summary><c>building</c></summary>
    public static ReleaseStage Building { get; } = new("building");

    /// <summary><c>built</c></summary>
    public static ReleaseStage Built { get; } = new("built");

    /// <summary><c>on_staging</c></summary>
    public static ReleaseStage OnStaging { get; } = new("on_staging");

    /// <summary><c>signed_off</c></summary>
    public static ReleaseStage SignedOff { get; } = new("signed_off");

    /// <summary><c>in_production</c></summary>
    public static ReleaseStage InProduction { get; } = new("in_production");

    /// <summary><c>replaced</c></summary>
    public static ReleaseStage Replaced { get; } = new("replaced");

    /// <summary><c>failed</c></summary>
    public static ReleaseStage Failed { get; } = new("failed");

    /// <summary><c>superseded</c></summary>
    public static ReleaseStage Superseded { get; } = new("superseded");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "building"
                or "built"
                or "on_staging"
                or "signed_off"
                or "in_production"
                or "replaced"
                or "failed"
                or "superseded";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>building</c></summary>
        public const string Building = "building";

        /// <summary><c>built</c></summary>
        public const string Built = "built";

        /// <summary><c>on_staging</c></summary>
        public const string OnStaging = "on_staging";

        /// <summary><c>signed_off</c></summary>
        public const string SignedOff = "signed_off";

        /// <summary><c>in_production</c></summary>
        public const string InProduction = "in_production";

        /// <summary><c>replaced</c></summary>
        public const string Replaced = "replaced";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>superseded</c></summary>
        public const string Superseded = "superseded";
    }

    static ReleaseStage IStringEnum<ReleaseStage>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ReleaseStage(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

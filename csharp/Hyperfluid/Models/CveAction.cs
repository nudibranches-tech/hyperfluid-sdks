// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a matching rule does, from the mildest to the most disruptive.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CveAction>))]
public readonly partial record struct CveAction(string Value) : IStringEnum<CveAction>
{
    /// <summary><c>alert</c></summary>
    public static CveAction Alert { get; } = new("alert");

    /// <summary><c>block_deploy</c></summary>
    public static CveAction BlockDeploy { get; } = new("block_deploy");

    /// <summary><c>cut_egress</c></summary>
    public static CveAction CutEgress { get; } = new("cut_egress");

    /// <summary><c>cut_ingress</c></summary>
    public static CveAction CutIngress { get; } = new("cut_ingress");

    /// <summary><c>isolate</c></summary>
    public static CveAction Isolate { get; } = new("isolate");

    /// <summary><c>stop</c></summary>
    public static CveAction Stop { get; } = new("stop");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "alert" or "block_deploy" or "cut_egress" or "cut_ingress" or "isolate" or "stop";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>alert</c></summary>
        public const string Alert = "alert";

        /// <summary><c>block_deploy</c></summary>
        public const string BlockDeploy = "block_deploy";

        /// <summary><c>cut_egress</c></summary>
        public const string CutEgress = "cut_egress";

        /// <summary><c>cut_ingress</c></summary>
        public const string CutIngress = "cut_ingress";

        /// <summary><c>isolate</c></summary>
        public const string Isolate = "isolate";

        /// <summary><c>stop</c></summary>
        public const string Stop = "stop";
    }

    static CveAction IStringEnum<CveAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CveAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}

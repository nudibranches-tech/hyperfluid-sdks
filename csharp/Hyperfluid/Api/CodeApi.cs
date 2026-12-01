// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization.Metadata;
using System.Threading;
using System.Threading.Tasks;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>The <c>code</c> operations, as <see cref="IHyperfluidClient.Code"/> exposes them; mock it in tests.</summary>
public interface ICodeApi
{
    /// <summary>The same operations, returning the status and headers of the response with its body.</summary>
    ICodeApiWithRawResponse WithRawResponse { get; }

    /// <summary>The <c>profiles</c> operations.</summary>
    ICodeProfilesApi Profiles { get; }

    /// <summary>The <c>sessions</c> operations.</summary>
    ICodeSessionsApi Sessions { get; }
}

/// <summary>The <c>code</c> operations, returning the status and headers of the response with its body.</summary>
public interface ICodeApiWithRawResponse
{
    /// <summary>The <c>profiles</c> operations, returning the status and headers of the response with its body.</summary>
    ICodeProfilesApiWithRawResponse Profiles { get; }

    /// <summary>The <c>sessions</c> operations, returning the status and headers of the response with its body.</summary>
    ICodeSessionsApiWithRawResponse Sessions { get; }
}

/// <summary>The <c>code</c> operations. Get it from <see cref="HyperfluidClient.Code"/>.</summary>
public sealed partial class CodeApi : ICodeApi
{
    internal CodeApi(ApiTransport transport)
    {
        WithRawResponse = new(transport);
        Profiles = new(transport);
        Sessions = new(transport);
    }

    /// <inheritdoc cref="ICodeApi.WithRawResponse"/>
    public CodeApiWithRawResponse WithRawResponse { get; }

    ICodeApiWithRawResponse ICodeApi.WithRawResponse => WithRawResponse;

    /// <inheritdoc cref="ICodeApi.Profiles"/>
    public CodeProfilesApi Profiles { get; }

    ICodeProfilesApi ICodeApi.Profiles => Profiles;

    /// <inheritdoc cref="ICodeApi.Sessions"/>
    public CodeSessionsApi Sessions { get; }

    ICodeSessionsApi ICodeApi.Sessions => Sessions;
}

/// <summary>The <c>code</c> operations, returning the status and headers of the response with its body.</summary>
public sealed class CodeApiWithRawResponse : ICodeApiWithRawResponse
{
    private readonly ApiTransport _transport;

    internal CodeApiWithRawResponse(ApiTransport transport)
    {
        _transport = transport;
        Profiles = new(transport);
        Sessions = new(transport);
    }

    /// <inheritdoc cref="ICodeApiWithRawResponse.Profiles"/>
    public CodeProfilesApiWithRawResponse Profiles { get; }

    ICodeProfilesApiWithRawResponse ICodeApiWithRawResponse.Profiles => Profiles;

    /// <inheritdoc cref="ICodeApiWithRawResponse.Sessions"/>
    public CodeSessionsApiWithRawResponse Sessions { get; }

    ICodeSessionsApiWithRawResponse ICodeApiWithRawResponse.Sessions => Sessions;
}

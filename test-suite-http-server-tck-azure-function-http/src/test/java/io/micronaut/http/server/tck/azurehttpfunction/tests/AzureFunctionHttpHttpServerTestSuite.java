package io.micronaut.http.server.tck.azurehttpfunction.tests;

import org.junit.platform.suite.api.*;

@Suite
@ExcludeTags({"multipart", "max-request-size"}) // multipart form fields are not bound from an Azure function request; the CORS tests post force=true as multipart to /refresh; the request body is handed over whole, so max-request-size is not enforced
@ExcludeClassNamePatterns({
        "io.micronaut.http.server.tck.tests.filter.FilterMutatedRequestTest", // the mutable request view of a filter is not supported by the Azure function request
        "io.micronaut.http.server.tck.tests.BodyTest",
        "io.micronaut.http.server.tck.tests.FilterProxyTest",
        "io.micronaut.http.server.tck.tests.ErrorHandlerFluxTest", // test fails testErrorHandlerWithFluxChunkedSignaledDelayedError
        "io.micronaut.http.server.tck.tests.forms.FormBindingDeadlockTest",
        "io.micronaut.http.server.tck.tests.forms.FormsJacksonAnnotationsTest", // test fails httpClientFormSubmissionsDoesNotSupportJacksonAnnotations"
        "io.micronaut.http.server.tck.tests.forms.UploadTest",
        // Tests that came with core 5.2.23 and 5.3: they need a server port, or HTTP features the Azure function runtime
        // does not support yet, so remove them from here once it does
        "io.micronaut.http.server.tck.tests.NamedBodyAsyncTest",
        "io.micronaut.http.server.tck.tests.ReadableBodyTest",
        "io.micronaut.http.server.tck.tests.UnconsumedStreamingBodyTest",
        "io.micronaut.http.server.tck.tests.body.AsyncRequestBodyTest",
        "io.micronaut.http.server.tck.tests.exceptions.BodyWriterExceptionTest",
        "io.micronaut.http.server.tck.tests.filter.AsyncRequestBodyOfTest",
        "io.micronaut.http.server.tck.tests.filter.ControllerFilterInPlaceUriChangeTest",
        "io.micronaut.http.server.tck.tests.filter.ControllerFilterMutatedBodyTest",
        "io.micronaut.http.server.tck.tests.filter.ControllerFilterRequestChangesTest",
        "io.micronaut.http.server.tck.tests.filter.ControllerFilterWrapperTest",
        "io.micronaut.http.server.tck.tests.filter.FilterBodyAfterClearedBodyTest",
        "io.micronaut.http.server.tck.tests.filter.PreMatchingUriFilterTest",
        "io.micronaut.http.server.tck.tests.filter.RequestFilterCompletionStageTest",
        "io.micronaut.http.server.tck.tests.forms.FormArgumentsTest",
        "io.micronaut.http.server.tck.tests.forms.FormFilterTest",
        "io.micronaut.http.server.tck.tests.forms.UploadArrivalOrderTest",
        "io.micronaut.http.server.tck.tests.fuzz.HttpServerFuzzTest",
        "io.micronaut.http.server.tck.tests.raw.RawProxyTest",
        "io.micronaut.http.server.tck.tests.raw.TrailersRelayTest",
        "io.micronaut.http.server.tck.tests.raw.UpgradeRelayTest",
        "io.micronaut.http.server.tck.tests.routing.AsyncRequestBodyTest",
        "io.micronaut.http.server.tck.tests.routing.FilterInPlaceUriChangeTest",
        "io.micronaut.http.server.tck.tests.routing.FilterMutatedBodyTest",
        "io.micronaut.http.server.tck.tests.routing.FilterRequestChangesTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteAnyMethodMediaTypesTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteAnyMethodTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteBodyConditionsResolutionTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteBodyConditionsTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteBodyElementsTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteBodyStagesTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteConditionCombinationsTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteConsumesAllTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteLocatorMatchingTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRoutePortPropertyTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRoutePortTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteResponseTypeTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteServerSentEventsTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRouteTypedLocatorTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRoutesDocsParityTest",
        "io.micronaut.http.server.tck.tests.routing.HandlerRoutesTest",
        "io.micronaut.http.server.tck.tests.routing.PropagatedContextParityTest",
        "io.micronaut.http.server.tck.tests.routing.StaticResourcesRoutesTest",
        "io.micronaut.http.server.tck.tests.staticresources.PreCompressedStaticResourcesTest",
        "io.micronaut.http.server.tck.tests.staticresources.StaticResourceCacheTest",
        "io.micronaut.http.server.tck.tests.websocket.FunctionalWebSocketRouteTest",
        "io.micronaut.http.server.tck.tests.websocket.ServerWebSocketTest"
})
@SelectPackages("io.micronaut.http.server.tck.tests")
@SuiteDisplayName("HTTP Server TCK for Azure Functions")
public class AzureFunctionHttpHttpServerTestSuite {
}
